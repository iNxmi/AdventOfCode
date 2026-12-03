package com.memphis.aoc.task

import com.memphis.aoc.CHALLENGE_RANGE
import com.memphis.aoc.YEAR_RANGE
import io.github.cdimascio.dotenv.dotenv
import io.github.oshai.kotlinlogging.KotlinLogging
import org.jsoup.HttpStatusException
import org.jsoup.Jsoup
import java.nio.file.Paths
import java.security.MessageDigest
import java.time.LocalDateTime
import java.time.Month
import java.time.OffsetDateTime
import java.time.ZoneOffset

class Remote {

    companion object {
        private val TOKEN_ORIGINAL = dotenv().get("SESSION")
        private val TOKEN_HASH = MessageDigest.getInstance("SHA-256").digest(TOKEN_ORIGINAL.toByteArray())
        private val TOKEN_STRING = TOKEN_HASH.toHexString()

        private val CACHE_INPUT = Cache(Paths.get("cache/$TOKEN_STRING/input.json"))
        private val CACHE_SOLUTION_A = Cache(Paths.get("cache/$TOKEN_STRING/solutions_a.json"))
        private val CACHE_SOLUTION_B = Cache(Paths.get("cache/$TOKEN_STRING/solutions_b.json"))

        //UTC-5
        private val AOC_TIME_ZONE = ZoneOffset.ofHours(-5)

        private val log = KotlinLogging.logger(this.javaClass.name)

        fun verify(year: Int, challenge: Int) {
            require(YEAR_RANGE.contains(year)) { "Year must be in '$YEAR_RANGE'" }

            val challengeRange = CHALLENGE_RANGE[year]!!
            require(challengeRange.contains(challenge)) { "Challenge must be in '$challengeRange'" }

            val request = LocalDateTime.of(year, Month.DECEMBER, challenge, 0, 0).atOffset(AOC_TIME_ZONE)
            val current = OffsetDateTime.now(AOC_TIME_ZONE)
            require(request.isBefore(current)) { "Cannot request the future. request=$request current=$current" }
        }

        fun getInput(year: Int, challenge: Int): String {
            verify(year, challenge)

            val id = year * 100 + challenge
            if (!CACHE_INPUT.containsKey(id)) {
                CACHE_INPUT[id] = fetchInput(year, challenge)
                CACHE_INPUT.write()
            }

            return CACHE_INPUT[id]!!
        }

        fun getSolutions(year: Int, challenge: Int): Map<Part.Suffix, String?> {
            verify(year, challenge)

            val id = year * 100 + challenge

            if (!CACHE_SOLUTION_A.contains(id) || !CACHE_SOLUTION_B.contains(id)) {
                val raw = fetchSolutions(year, challenge)

                if (!CACHE_SOLUTION_A.containsKey(id)) {
                    val solution = raw.first
                    if (solution != null) {
                        CACHE_SOLUTION_A[id] = solution
                        CACHE_SOLUTION_A.write()
                    }
                }

                if (!CACHE_SOLUTION_B.containsKey(id)) {
                    val solution = raw.second
                    if (solution != null) {
                        CACHE_SOLUTION_B[id] = solution
                        CACHE_SOLUTION_B.write()
                    }
                }
            }

            return mutableMapOf<Part.Suffix, String?>().apply {
                put(Part.Suffix.A, CACHE_SOLUTION_A.getOrDefault(id, null))
                put(Part.Suffix.B, CACHE_SOLUTION_B.getOrDefault(id, null))
            }
        }

        private fun fetchInput(year: Int, challenge: Int): String {
            val url = "https://adventofcode.com/$year/day/$challenge/input"
            log.info { ("Fetching %04d_%02d Input -> %s").format(year, challenge, url) }

            val doc = fetchDocument(url, TOKEN_ORIGINAL)
            val string = doc.connection().execute().body().trim()

            return string
        }

        private fun fetchSolutions(year: Int, challenge: Int): Pair<String?, String?> {
            val url = "https://adventofcode.com/$year/day/$challenge"
            log.info { ("Fetching %04d_%02d Solutions -> %s").format(year, challenge, url) }

            val doc = fetchDocument(url, TOKEN_ORIGINAL)
            val string = doc.connection().execute().body().trim()

            val results = Regex("<p>Your puzzle answer was <code>.*</code>\\.</p>").findAll(string).map {
                it.value
                    .replace("<p>Your puzzle answer was <code>", "")
                    .replace("</code>.</p>", "")
                    .trim()
            }.toList()

            return Pair(results.getOrNull(0), results.getOrNull(1))
        }

        private fun fetchDocument(url: String, token: String) = try {
            Jsoup.connect(url)
                .cookie("session", token)
                .get()
        } catch (e: HttpStatusException) {
            throw HttpStatusException(
                "HTTP error fetching URL -> Is your SESSION invalid?",
                e.statusCode,
                e.url
            )
        }

    }
}