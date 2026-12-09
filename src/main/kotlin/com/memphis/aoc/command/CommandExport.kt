package com.memphis.aoc.command

import com.memphis.aoc.CHALLENGE_RANGE
import com.memphis.aoc.YEAR_RANGE
import com.memphis.aoc.challenge.Status
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlinx.html.*
import kotlinx.html.stream.createHTML
import java.awt.Desktop
import java.nio.file.Files
import java.nio.file.Paths
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*
import kotlin.time.DurationUnit
import kotlin.time.measureTimedValue

object CommandExport : Command("export") {

    private const val CSS = """
        html                            { font-family: "Source Code Pro", monospace; background: rgb(15, 15, 35); font-size: 24px; }
        a                               { color: #009900; text-decoration: none; }
        a:hover, a:focus                { color: #99ff99; }
        body                            { margin: 0; display: flex; justify-content: space-evenly; }
    
        .title                          { background: #ffffff11; text-align: center; padding: 5px; user-select: none; }
        .content                        { display: inline-flex; flex-direction: column; gap: 50px; justify-content: space-evenly; padding: 50px; }
        .ascii-art                      { display: flex; flex-direction: column; white-space: preserve-spaces;  color: #009900; text-align: center; user-select: none; }
        .year                           { display: flex; flex-direction: column; gap: 5px; }
        .challenges                     { display: flex; gap: 5px; }
        .challenge                      { flex-grow: 1; display: flex; flex-direction: column; width: 100px; height: 100px; justify-content: space-evenly; gap: 5px; }
        .part                           { display: flex; flex-direction: column; justify-content: space-evenly; background: #ffffff22; flex-grow: 1; color: transparent; text-align: center; user-select: none; }
        .part:hover, .part:focus        { background: #ffffff33; color: #009900; text-shadow: black 0 0 5px;  }
        .green                          { background: #0099007f; }
        .green:hover, .green:focus      { background: #0099008f; }
        .yellow                         { background: #F2DF447f; }
        .yellow:hover, .yellow:focus    { background: #F2DF448f; }
        .red                            { background: #ff00007f; }
        .red:hover, .red:focus          { background: #ff00008f; }
    
        .progress-bar                   { background: #ffffff11; border: none; }
    
        .footer                         { display: flex; color: #009900; justify-content: center; gap: 1em; }
    """

    private val log = KotlinLogging.logger { this.javaClass.name }

    private fun getHTML(threads: Int): String {
        val (verifications, duration) = measureTimedValue {
            getSolutions().associateWith { solution ->
                log.info {solution.id}
                solution.getVerification()
            }
        }

        val stars = mutableMapOf<Int, Int>()
        verifications.forEach { (solution, verification) ->
            val year = solution.year.value
            if (verification.status == Status.SOLVED || verification.status == Status.FAILED)
                stars[year] = stars.getOrDefault(year, 0) + 1
        }

        val status = mutableMapOf<Int, String>()
        for ((solution, verification) in verifications) {
            val year = solution.year.value
            val challenge = solution.challenge.value
            val part = solution.part.value

            val string = if (verification.status == Status.FAILED) {
                "red"
            } else if (verification.status == Status.SOLVED && solution.bonus == null) {
                "yellow"
            } else if (verification.status == Status.SOLVED) {
                "green"
            } else continue

            status[year * 1000 + challenge * 10 + part] = string
        }

        return createHTML().html {
            head { style { unsafe { +CSS } } }
            body {
                div(classes = "content") {
                    a(classes = "ascii-art", href = "https://adventofcode.com/", target = "_blank") {
                        span { +"  /$$$$$$         /$$                                     /$$                        /$$$$$$          /$$$$$$                    /$$           " }
                        span { +" /$\$__  $$       | $$                                    | $$                       /$\$__  $$        /$\$__  $$                  | $$           " }
                        span { +"| $$  \\ $$   /$$$$$$$  /$$    /$$  /$$$$$$   /$$$$$$$   /$$$$$$           /$$$$$$  | $$  \\__/       | $$  \\__/   /$$$$$$    /$$$$$$$   /$$$$$$ " }
                        span { +"| $$$$$$$$  /$\$__  $$ |  $$  /$$/ /$\$__  $$ | $\$__  $$ |_  $\$_/          /$\$__  $$ | $$$$           | $$        /$\$__  $$  /$\$__  $$  /$\$__  $$" }
                        span { +"| $\$__  $$ | $$  | $$  \\  $$/$$/ | $$$$$$$$ | $$  \\ $$   | $$           | $$  \\ $$ | $\$_/           | $$       | $$  \\ $$ | $$  | $$ | $$$$$$$$" }
                        span { +"| $$  | $$ | $$  | $$   \\  $$$/  | $\$_____/ | $$  | $$   | $$ /$$       | $$  | $$ | $$             | $$    $$ | $$  | $$ | $$  | $$ | $\$_____/" }
                        span { +"| $$  | $$ |  $$$$$$$    \\  $/   |  $$$$$$$ | $$  | $$   |  $$$$/       |  $$$$$$/ | $$             |  $$$$$$/ |  $$$$$$/ |  $$$$$$$ |  $$$$$$$" }
                        span { +"|__/  |__/  \\_______/     \\_/     \\_______/ |__/  |__/    \\___/          \\______/  |__/              \\______/   \\______/   \\_______/  \\_______/" }
                    }

                    val years = YEAR_RANGE.map { it }.reversed().toSet()
                    for (year in years) div(classes = "year") {
                        val challengeRange = CHALLENGE_RANGE[year]!!
                        val challenges = challengeRange.map { it }.toSet()

                        val currentStars = stars.getOrDefault(year, 0)
                        val maxStars = challengeRange.count() * 2
                        val completion = (currentStars.toFloat() / maxStars.toFloat()) * 100.0f
                        a(classes = "title", href = "https://adventofcode.com/$year", target = "_blank") {
                            +"[$year] ($currentStars/$maxStars - ${
                                ("%.1f").format(
                                    locale = Locale.US,
                                    completion
                                )
                            }%)"
                        }

                        div(classes = "challenges") {
                            for (challenge in challenges) div(classes = "challenge") {
                                a(
                                    classes = "part ${status.getOrDefault(year * 1000 + challenge * 10, "")}",
                                    href = "https://adventofcode.com/$year/day/$challenge",
                                    target = "_blank"
                                ) { +"[${challenge}A]" }
                                a(
                                    classes = "part ${status.getOrDefault(year * 1000 + challenge * 10 + 1, "")}",
                                    href = "https://adventofcode.com/$year/day/$challenge#part2",
                                    target = "_blank"
                                ) { +"[${challenge}B]" }
                            }
                        }

                        progress(classes = "progress-bar") {
                            value = "$currentStars"
                            max = "$maxStars"
                        }
                    }

                    div(classes = "footer") {
                        span { a(href = "https://github.com/iNxmi/AdventOfCode") { +"[Memphis Herghelegiu]" } }

                        val formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd")
                        val date = LocalDate.now().format(formatter)
                        span { +"[$date]" }

                        span { +"[${duration.toString(DurationUnit.SECONDS, 2)} - $threads Threads]" }

                        val sum = stars.values.sum()
                        val limit = CHALLENGE_RANGE.map { it.value.count() }.sum() * 2
                        val percent = sum.toDouble() / limit.toDouble() * 100.0
                        val percentFormatted = ("%.2f").format(locale = Locale.US, percent)
                        span { +"[$sum/$limit - $percentFormatted%]" }
                    }
                }
            }
        }
    }

    override fun run() {
        val html = getHTML(threads = 4)

        val path = Paths.get("export/verifications.html")
        Files.writeString(path, html)

        Desktop.getDesktop().open(path.toFile())
    }

}