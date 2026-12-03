/*
    JAI JAGANNATH!
*/
//@Author : zanj0

package day03

import java.io.BufferedReader
import java.io.File
import java.math.BigInteger
import kotlin.math.abs

typealias lli = Long

val LOCAL = System.getProperty("LOCAL") != null  // ← enable locally via java -DLOCAL=true; leave off for AoC
const val MOD = 1000000007L
const val inf = 1000000000000000000L

val <A, B> Pair<A, B>.ff: A get() = first
val <A, B> Pair<A, B>.ss: B get() = second
fun <T> MutableList<T>.pb(x: T) = add(x)

fun ps(x: Double, y: Int): String = String.format("%.${y}f", x)

inline fun w(block: () -> Unit) {
    repeat(reader.readLine()!!.trim().toInt()) { block() }
}

val startTime = System.nanoTime()
fun timetaken() = System.err.println("Time : ${(System.nanoTime() - startTime) / 1e6}ms")

fun dbg(name: String, x: Any?) {
    if (LOCAL) System.err.println("[DBG] $name = $x")
}

// Fast IO setup, optionally redirects stdin to input.txt in LOCAL mode
lateinit var reader: BufferedReader

fun zanj0() {
    reader = if (LOCAL) File("input.txt").bufferedReader() else System.`in`.bufferedReader()
}

// --------------------------- String helpers ---------------------------

// Returns s with leading whitespace removed
fun LTrim(s: String): String = s.trimStart()

// Returns s with trailing whitespace removed
fun RTrim(s: String): String = s.trimEnd()

// Returns a copy of string with leading and trailing spaces removed
fun Trim(s: String): String = s.trim()

// Splits string by a single character delimiter
fun Split(s: String, delim: Char): List<String> = s.split(delim).filter { it.isNotEmpty() }

// Splits string on whitespace (like >> for words)
fun SplitWS(s: String): List<String> = s.split(Regex("\\s+")).filter { it.isNotEmpty() }

// Checks if s starts with prefix pref
fun StartsWith(s: String, pref: String): Boolean = s.startsWith(pref)

// Checks if s ends with suffix suf
fun EndsWith(s: String, suf: String): Boolean = s.endsWith(suf)

// Replaces all occurrences of 'from' with 'to' in string
fun ReplaceAll(s: String, from: String, to: String): String =
    if (from.isEmpty()) s else s.replace(from, to)

// Joins list of lli into a single string separated by sep
fun Join(v: List<lli>, sep: String): String = v.joinToString(sep)

// --------------------------- Parsing helpers ---------------------------

// Converts string to lli (supports +/- and arbitrary base up to 36)
fun ToLLI(s: String, base: Int = 10): lli {
    var x: lli = 0
    var neg = false
    var i = 0
    while (i < s.length && s[i].isWhitespace())
        ++i
    if (i < s.length && (s[i] == '-' || s[i] == '+')) {
        neg = (s[i] == '-')
        ++i
    }
    while (i < s.length) {
        val c = s[i]
        if (c.isWhitespace()) break
        val d = when (c) {
            in '0'..'9' -> c - '0'
            in 'a'..'z' -> c - 'a' + 10
            in 'A'..'Z' -> c - 'A' + 10
            else -> break
        }
        if (d >= base) break
        x = x * base + d
        ++i
    }
    return if (neg) -x else x
}

// Extracts all (possibly negative) integers from a string
fun ExtractAllNums(s: String): List<lli> {
    val res = mutableListOf<lli>()
    var cur: lli = 0
    var sign = 1
    var in_num = false
    for (i in 0..s.length) {
        val c = if (i < s.length) s[i] else ' '
        if (c == '-' && !in_num) {
            in_num = true
            sign = -1
            cur = 0
        } else if (c in '0'..'9') {
            if (!in_num) {
                in_num = true
                sign = 1
                cur = (c - '0').toLong()
            } else {
                cur = cur * 10 + (c - '0')
            }
        } else {
            if (in_num) {
                res.pb(sign * cur)
                in_num = false
                cur = 0
                sign = 1
            }
        }
    }
    return res
}

// --------------------------- I/O helpers ---------------------------

// Reads all lines from given reader into a list
fun ReadLines(input: BufferedReader = reader): List<String> = input.readLines()

// Splits lines into blocks separated by blank lines
fun SplitBlocks(lines: List<String>): List<List<String>> {
    val blocks = mutableListOf<List<String>>()
    var cur = mutableListOf<String>()
    for (ln in lines) {
        if (ln.isEmpty()) {
            if (cur.isNotEmpty()) {
                blocks.pb(cur)
                cur = mutableListOf()
            }
        } else {
            cur.pb(ln)
        }
    }
    if (cur.isNotEmpty()) blocks.pb(cur)
    return blocks
}

// --------------------------- Math helpers ---------------------------

// Returns ceil(a / b) for integers
fun CeilDiv(a0: lli, b0: lli): lli {
    var a = a0
    var b = b0
    if (b < 0) { a = -a; b = -b }
    if (a >= 0) return (a + b - 1) / b
    return a / b
}

// Returns floor(a / b) for integers
fun FloorDiv(a0: lli, b0: lli): lli {
    var a = a0
    var b = b0
    if (b < 0) { a = -a; b = -b }
    if (a >= 0) return a / b
    return -((-a + b - 1) / b)
}

// Computes Manhattan distance between two integer points
fun Manhattan(a: Pair<lli, lli>, b: Pair<lli, lli>): lli = abs(a.ff - b.ff) + abs(a.ss - b.ss)

// Returns x^2 for Int, Long or Double
fun Sqr(x: Int) = x * x
fun Sqr(x: lli) = x * x
fun Sqr(x: Double) = x * x

// (a + b) mod m with proper handling of negatives
fun Add(a0: lli, b0: lli, m: lli): lli {
    var a = a0 % m
    if (a < 0) a += m
    var b = b0 % m
    if (b < 0) b += m
    a += b
    if (a >= m) a -= m
    return a
}

// (a * b) mod m using BigInteger intermediate
fun Mul(a: lli, b: lli, m: lli): lli =
    BigInteger.valueOf(a).multiply(BigInteger.valueOf(b)).mod(BigInteger.valueOf(m)).toLong()

// a^e mod m using fast exponentiation
fun FastPow(a0: lli, e0: lli, m: lli): lli {
    var a = a0 % m
    if (a < 0) a += m
    var e = e0
    var r = 1 % m
    while (e > 0) {
        if ((e and 1L) == 1L) r = Mul(r, a, m)
        a = Mul(a, a, m)
        e = e shr 1
    }
    return r
}

// GCD for lli (non-negative result)
fun GCD(a0: lli, b0: lli): lli {
    var a = abs(a0)
    var b = abs(b0)
    while (b != 0L) {
        val t = a % b
        a = b
        b = t
    }
    return a
}

// LCM for lli, handles zero safely
fun LCM(a: lli, b: lli): lli {
    if (a == 0L || b == 0L) return 0
    return (a / GCD(a, b)) * b
}

// --------------------------- Grid helpers ---------------------------

// 4-direction deltas (up, right, down, left)
val DX4 = intArrayOf(-1, 0, 1, 0)
val DY4 = intArrayOf(0, 1, 0, -1)

// 8-direction deltas (including diagonals)
val DX8 = intArrayOf(-1, -1, -1, 0, 0, 1, 1, 1)
val DY8 = intArrayOf(-1, 0, 1, -1, 1, -1, 0, 1)

// Checks if (r, c) lies within grid [0..R) x [0..C)
fun IsInside(r: Int, c: Int, R: Int, C: Int): Boolean = (0 <= r && r < R && 0 <= c && c < C)

/*
────────────────────────────────────────────────────────────────────────
    Problem-specific part (edit per day)
────────────────────────────────────────────────────────────────────────
*/

fun Part1(lines: List<String>) {

    print("Part 1: ")
    val n = lines.size
    var ret: lli = 0
    for (r in 0 until n) {

        for (c1 in 0 until lines[r].length) {
            if (lines[r][c1] != '#') continue
            for (c2 in c1 + 1 until lines[r].length) {
                if (lines[r][c2] != '#') continue
                val r2 = r + (c2 - c1)
                if (r2 >= lines.size) break
                if (lines[r2].length > c2 && lines[r2][c1] == '#' && lines[r2][c2] == '#')
                    ++ret
            }
        }
    }
    println(ret)
}

fun Part2(lines: List<String>) {
    print("Part 2: ")

    val pts = mutableListOf<Pair<Int, Int>>()
    var n = lines.size
    for (i in 0 until n) {
        for (j in 0 until lines[i].length) {
            if (lines[i][j] == '#') {
                pts.pb(i to j)
            }
        }
    }

    var ret: lli = 0
    n = pts.size

    for (i in 0 until n) {
        for (j in 0 until n) {
            val dr = pts[j].ff - pts[i].ff
            val dc = pts[j].ss - pts[i].ss

            if (dr <= 0 || dc < 0) continue
            val r3 = pts[i].ff + dc
            val c3 = pts[i].ss - dr

            val r4 = pts[j].ff + dc
            val c4 = pts[j].ss - dr
            if (IsInside(r3, c3, lines.size, lines[0].length) &&
                IsInside(r4, c4, lines.size, lines[0].length)) {
                if (lines[r3][c3] == '#' && lines[r4][c4] == '#') {
                    ret++
                }
            }
        }
    }

    println(ret)
}

fun main() {
    zanj0()

    val lines = ReadLines()

    Part1(lines)

    Part2(lines)

    timetaken()
}

/*
    GOLDEN RULES
    • Solutions are simple.
    • Proofs are simple.
    • Implementations are simple.
*/
