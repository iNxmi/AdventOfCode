aoc() {
    if [ $# -gt 0 ]; then
        gradle run --args="$*"
    else
        gradle run
    fi
}