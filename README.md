# Advent of Code 2026 in Kotlin

[Day 1](src/Day01.kt) reads one value per line from standard input and prints labeled answers for both parts. Timing goes to standard error.

[Day 2](src/Day02.kt) reads color sequences from standard input. Run it with `kotlinc src/Day02.kt -include-runtime -d /tmp/aoc-day02.jar` followed by `java -jar /tmp/aoc-day02.jar < src/Day02.txt`.

[Day 3](src/Day03.kt) counts axis-aligned squares and squares of any orientation in a grid read from standard input.

[Day 4](src/Day04.kt) finds the shortest repeating periods compatible with wildcard characters. It reads from standard input.

[Day 5](src/Day05.kt) reads microwave buttons from standard input and prints both sums of reachable display values.

[Day 6](src/Day06.kt) reads grid connections from standard input and prints the center node and the coordinates of node 2026.

[Day 7](src/Day07.kt) reads location rules from standard input and prints the coordinates of SHOVEL and X.

[Day 8](src/Day08.kt) traces characters through mirrored blocks to print the requested substring for each part.

[Day 9](src/Day09.kt) reads a grid of traces from standard input and calculates printing costs for both parts.

[Day 10](src/Day10.kt) reads region maps from standard input and finds the minimum moves to shelter all robots using individual or broadcast instructions.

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
