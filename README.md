# Advent of Code

Kotlin framework, CLI, and solutions for [Advent of Code](https://adventofcode.com/) (`2015`–`2026`), featuring automatic input/answer fetching with local caching, JSON example tests, percentile benchmarking, and an HTML progress dashboard.

## Requirements

- **JDK 25** (configured via Gradle JVM toolchain)
- **Gradle Wrapper** (`./gradlew`, Gradle 9.6.1)
- **Nix (optional):** [`flake.nix`](flake.nix) provides a ready-to-use shell with JDK 25 and Gradle 9:
  ```bash
  nix develop
  ```

## Setup

### 1. Configure `.env`

Required for commands that fetch puzzle inputs or submitted answers from Advent of Code (`run`, `verify`, `benchmark`, `export`):

1. Log in to [adventofcode.com](https://adventofcode.com/) and copy your `session` cookie (for example, using [Cookie-Editor](https://addons.mozilla.org/en-US/firefox/addon/cookie-editor/) on Firefox).
2. Copy [`.env.template`](.env.template) to `.env`:
   ```bash
   cp .env.template .env
   ```
3. Set your cookie in `.env`:
   ```env
   SESSION=<your_session_cookie>
   ```

Fetched puzzle inputs and submitted answers are cached locally under `cache/<sha256(SESSION)>/` (`input.json`, `solutions_a.json`, `solutions_b.json`) so each day is only requested once per account.

### 2. Optional Shell Helper

[`.bashrc`](.bashrc) defines an `aoc` function wrapping `gradle run --args="$*"`:

```bash
source .bashrc
aoc run -y 2025 -c 1
```

## Usage

Run via the Gradle wrapper:

```bash
./gradlew run --args="<command> [options]"
```

Or build and run a fat JAR with Shadow:

```bash
./gradlew shadowJar
java -jar build/libs/AdventOfCode-1.0.0-all.jar <command> [options]
```

### Commands

| Command | Description |
| :--- | :--- |
| `run` | Runs matching solutions against cached/fetched puzzle input and prints a Markdown table (`ID`, `Result`, `Time`). |
| `test` | Runs matching solutions against local example fixtures in `src/main/resources/test/` (does not require `.env`). |
| `verify` | Compares solution output against your accepted answers on `adventofcode.com` (`SOLVED`, `FAILED`, `UNSOLVED`). |
| `benchmark` | Runs `1,024` warmup and `4,096` measured iterations per solution, reporting `P50`, `P95`, and `P99` latencies. |
| `export` | Verifies solutions, writes [`export/verifications.html`](export/verifications.html), and opens it in the default browser. |

### Filter Options

All commands support filtering discovered solutions:

| Option | Short | Description |
| :--- | :--- | :--- |
| `--year <int>` | `-y` | Filter by year (`2015`–`2026`). |
| `--challenge <int>` | `-c` | Filter by day (`1`–`25` for `2015`–`2024`, `1`–`12` from `2025` onward). |
| `--part <int>` | `-p` | Filter by part (`0` = Part A / Part 1, `1` = Part B / Part 2). |

### Examples

```bash
# Run all parts for 2025 Day 1
./gradlew run --args="run -y 2025 -c 1"

# Run example tests for 2026 Day 8 Part 2
./gradlew run --args="test -y 2026 -c 8 -p 1"

# Verify all implemented solutions for 2015
./gradlew run --args="verify -y 2015"

# Benchmark 2024 Day 11 Part 2
./gradlew run --args="benchmark -y 2024 -c 11 -p 1"

# Regenerate the HTML verification dashboard
./gradlew run --args="export"
```

## Project Structure

```text
.
├── src/main/kotlin/com/memphis/aoc/
│   ├── Application.kt          # Clikt CLI entry point
│   ├── Constant.kt             # Supported years and per-year day ranges
│   ├── challenge/              # Solution base class, Remote fetcher, Cache, Benchmark, Verification
│   ├── command/                # CLI subcommands (run, test, verify, benchmark, export)
│   ├── exception/              # Custom AoC exceptions
│   ├── extension/              # Math/combinatorics helpers & Markdown table printers
│   └── solution/               # Solutions grouped by y<year>/c<day>/ and shared helpers (common/)
├── src/main/resources/
│   ├── test/<year>/            # Example test fixtures (<year>_<day>_<part>.json)
│   ├── ascii_alphabet.json     # 5x6 ASCII-art character lookup table
│   └── logback.xml             # Colored console logging configuration
├── export/
│   └── verifications.html      # Generated HTML verification and completion overview
├── .bashrc                     # Optional `aoc` shell helper
├── .env.template               # Template for AoC SESSION cookie
├── build.gradle.kts            # Kotlin 2.4.20, JVM 25, Gradle Shadow & dependencies
└── flake.nix                   # Nix development shell (JDK 25 + Gradle 9)
```

- **Solutions:** [`src/main/kotlin/com/memphis/aoc/solution`](src/main/kotlin/com/memphis/aoc/solution)
- **CLI Commands:** [`src/main/kotlin/com/memphis/aoc/command`](src/main/kotlin/com/memphis/aoc/command)
- **Verification Dashboard:** [`export/verifications.html`](export/verifications.html)

## Writing Solutions & Tests

Solutions are discovered automatically via ClassGraph by scanning `com.memphis.aoc.solution` for concrete `object` subclasses of [`Solution`](src/main/kotlin/com/memphis/aoc/challenge/Solution.kt):

1. Create an abstract day class (e.g., `Y2026C01`) extending `Solution<InputType>` that defines `year`, `challenge`, and `getProcessedInput(raw: String)`.
2. Create singleton objects `Y2026C01P0` (`PART_0`) and `Y2026C01P1` (`PART_1`) implementing `getSolution(input: InputType)`.
3. Optionally add example tests at `src/main/resources/test/<year>/<year>_<day>_<part>.json` mapping each expected output to one or more raw inputs:
   ```json
   {
     "expected_output": [
       "example_input_1",
       "example_input_2"
     ]
   }
   ```

## Export Dashboard & Bonus

Running `export` generates [`export/verifications.html`](export/verifications.html) with per-year progress bars and status-colored cells:

- **Green:** Verified (`SOLVED`) with `bonus` recorded
- **Yellow:** Verified (`SOLVED`) without `bonus`
- **Red:** Verification mismatch (`FAILED`)
- **Uncolored:** Unsolved / not implemented

Bonus convention (tracked per part via `override val bonus`):
- Part A (`PART_0`) -> 5€
- Part B (`PART_1`) -> 10€

## Todo

- Solve every puzzle across all Advent of Code years (`2015`–`2026`).
