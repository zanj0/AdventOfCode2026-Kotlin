# Advent of Code 2026 in Kotlin

[Day 1](src/Day01.kt) reads one value per line from standard input and prints labeled answers for both parts. Timing goes to standard error.

## Build and run

From the repository root, compile with the included Gradle wrapper:

```sh
./gradlew compileKotlin
```

To run Day 1 directly with the Kotlin compiler and Java:

```sh
kotlinc src/Day01.kt -include-runtime -d /tmp/aoc-day01.jar
java -jar /tmp/aoc-day01.jar < src/Day01.txt
```

Keep personal puzzle input in the ignored local file `src/Day01.txt`.

[JetBrains Kotlin event](https://blog.jetbrains.com/kotlin/2026/11/advent-of-code-2026-in-kotlin/)
