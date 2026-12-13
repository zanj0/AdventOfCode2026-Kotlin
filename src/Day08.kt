/*
    JAI JAGANNATH!
*/
//@Author : zanj0

package day08

import java.io.BufferedOutputStream
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.io.PrintWriter
import java.math.BigInteger
import kotlin.math.abs

val LOCAL = System.getProperty("LOCAL") != null // ← enable locally via java -DLOCAL; keep it off for AoC
val <A, B> Pair<A, B>.ff: A get() = first
val <A, B> Pair<A, B>.ss: B get() = second
var <K, V> MutableMap.MutableEntry<K, V>.ss: V
    get() = value
    set(v) {
        setValue(v)
    }
fun <T> MutableList<T>.pb(x: T) = add(x)
const val MOD = 1000000007L
const val inf = 1000000000000000000L
fun ps(x: Double, y: Int) = String.format("%.${y}f", x)
inline fun w(block: () -> Unit)
{
    var x = cin.readLine()!!.trim().toInt()
    while (x-- > 0) block()
}
const val endl = "\n"
val START = System.nanoTime()
fun timetaken() = System.err.println("Time : " + (System.nanoTime() - START) / 1e6 + "ms")

typealias lli = Long

fun Fmt(x: Any?): String = when (x) {
    is Pair<*, *> -> "(" + Fmt(x.first) + "," + Fmt(x.second) + ")"
    is List<*> -> x.joinToString(",", "[", "]") { Fmt(it) }
    is Map<*, *> -> x.entries.joinToString(",", "{", "}") { Fmt(it.key) + ":" + Fmt(it.value) }
    else -> x.toString()
}

fun dbg(name: String, x: Any?)
{
    if (LOCAL) System.err.println("[DBG] " + name + " = " + Fmt(x))
}

lateinit var cin: BufferedReader
val cout = PrintWriter(BufferedOutputStream(System.out))

// Fast IO setup, optionally redirects stdin to input.txt in LOCAL mode
fun zanj0()
{
    cin = BufferedReader(InputStreamReader(System.`in`))
    if (LOCAL) cin = File("input.txt").bufferedReader()
}

// --------------------------- String helpers ---------------------------

// Removes leading whitespace from string (returns a new string)
fun LTrim(s: String): String
{
    return s.trimStart()
}

// Removes trailing whitespace from string (returns a new string)
fun RTrim(s: String): String
{
    return s.trimEnd()
}

// Returns a copy of string with leading and trailing spaces removed
fun Trim(s: String): String
{
    return RTrim(LTrim(s))
}

// Splits string by a single character delimiter
fun Split(s: String, delim: Char): MutableList<String>
{
    val res = mutableListOf<String>()
    val cur = StringBuilder()
    for (c in s) {
        if (c == delim) {
            if (cur.isNotEmpty()) res.pb(cur.toString())
            cur.clear()
        } else {
            cur.append(c)
        }
    }
    if (cur.isNotEmpty()) res.pb(cur.toString())
    return res
}

// Splits string on whitespace (like >> for words)
fun SplitWS(s: String): MutableList<String>
{
    val res = mutableListOf<String>()
    for (cur in s.split(Regex("\\s+"))) {
        if (cur.isNotEmpty()) res.pb(cur)
    }
    return res
}

// Checks if s starts with prefix pref
fun StartsWith(s: String, pref: String): Boolean
{
    return s.startsWith(pref)
}

// Checks if s ends with suffix suf
fun EndsWith(s: String, suf: String): Boolean
{
    return s.endsWith(suf)
}

// Replaces all occurrences of 'from' with 'to' in string
fun ReplaceAll(s: String, from: String, to: String): String
{
    if (from.isEmpty()) return s
    return s.replace(from, to)
}

// Joins vector of lli into a single string separated by sep
fun Join(v: List<lli>, sep: String): String
{
    return v.joinToString(sep)
}

// --------------------------- Parsing helpers ---------------------------

// Converts string to lli (supports +/- and arbitrary base up to 36)
fun ToLLI(s: String, base: Int = 10): lli
{
    var x = 0L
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
fun ExtractAllNums(s: String): MutableList<lli>
{
    val res = mutableListOf<lli>()
    var cur = 0L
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

// Reads all lines from given stream into MutableList<String>
fun ReadLines(inp: BufferedReader = cin): MutableList<String>
{
    val lines = mutableListOf<String>()
    while (true) {
        val s = inp.readLine() ?: break
        lines.pb(s)
    }
    return lines
}

// Splits lines into blocks separated by blank lines
fun SplitBlocks(lines: List<String>): MutableList<MutableList<String>>
{
    val blocks = mutableListOf<MutableList<String>>()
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
fun CeilDiv(a: lli, b: lli): lli
{
    var x = a
    var y = b
    if (y < 0) {
        x = -x
        y = -y
    }
    if (x >= 0) return (x + y - 1) / y
    return x / y
}

// Returns floor(a / b) for integers
fun FloorDiv(a: lli, b: lli): lli
{
    var x = a
    var y = b
    if (y < 0) {
        x = -x
        y = -y
    }
    if (x >= 0) return x / y
    return -((-x + y - 1) / y)
}

// Computes Manhattan distance between two integer points
fun Manhattan(a: Pair<lli, lli>, b: Pair<lli, lli>): lli
{
    return abs(a.ff - b.ff) + abs(a.ss - b.ss)
}

// Returns x^2 (Long and Double overloads)
fun Sqr(x: lli): lli
{
    return x * x
}

fun Sqr(x: Double): Double
{
    return x * x
}

// (a + b) mod m with proper handling of negatives
fun Add(a: lli, b: lli, m: lli): lli
{
    var x = a % m
    if (x < 0) x += m
    var y = b % m
    if (y < 0) y += m
    x += y
    if (x >= m) x -= m
    return x
}

// (a * b) mod m using a BigInteger intermediate
fun Mul(a: lli, b: lli, m: lli): lli
{
    return BigInteger.valueOf(a).multiply(BigInteger.valueOf(b)).mod(BigInteger.valueOf(m)).toLong()
}

// a^e mod m using fast exponentiation
fun FastPow(a: lli, e: lli, m: lli): lli
{
    var base = a % m
    if (base < 0) base += m
    var exp = e
    var r = 1 % m
    while (exp > 0) {
        if ((exp and 1L) == 1L) r = Mul(r, base, m)
        base = Mul(base, base, m)
        exp = exp shr 1
    }
    return r
}

// GCD for lli (non-negative result)
fun GCD(a: lli, b: lli): lli
{
    var x = a
    var y = b
    if (x < 0) x = -x
    if (y < 0) y = -y
    while (y != 0L) {
        val t = x % y
        x = y
        y = t
    }
    return x
}

// LCM for lli, handles zero safely
fun LCM(a: lli, b: lli): lli
{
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
fun IsInside(r: Int, c: Int, R: Int, C: Int): Boolean
{
    return (0 <= r && r < R && 0 <= c && c < C)
}

/*
────────────────────────────────────────────────────────────────────────
    Problem-specific part (edit per day)
────────────────────────────────────────────────────────────────────────
*/

/*
    Mirror string so  I can start from the last position and find the acutal character

    abcde
    Let's write the character based on indices
    012345 0 21 543
    0 = 0, 6
    1 = 1, 8
    2 = 2, 7

*/
var base_len = 0L

fun F(len: lli): lli
{
    return (len * (len + 1)) / 2L
}

fun GetBlock(idx: lli): lli
{
    var ret = 0L
    var low = 1L
    var high = 20000000L
    while (low <= high) {
        val mid = low + (high - low) / 2
        val total_len = base_len + F(mid)
        if (total_len >= idx) {
            ret = mid
            high = mid - 1
        } else
            low = mid + 1
    }
    return ret
}

var s = ""

fun GetChar(idx: lli): Char
{
    if (idx <= base_len) return s[(idx - 1).toInt()]

    val block = GetBlock(idx)
    val block_idx = idx - base_len - F(block - 1)
    val last_block_start = block
    val len = block - 1
    val last_idx = last_block_start + len - block_idx + 1
    return GetChar(last_idx)
}

fun Part1(lines: List<String>)
{
    cout.print("Part 1: ")
    var v = SplitWS(lines[0])
    s = v[1]
    base_len = s.length.toLong()

    v = SplitWS(lines[1])
    val start = v[2].toLong()

    v = SplitWS(lines[2])
    val len = v[2].toLong()
    for (i in 0 until len) {
        cout.print(GetChar(start + i))
    }

    cout.print(endl)
}

fun Part2(lines: List<String>)
{
    cout.print("Part 2: ")
    var v = SplitWS(lines[0])
    s = v[1]
    base_len = s.length.toLong()

    v = SplitWS(lines[1])
    var start = v[2].toLong()

    v = SplitWS(lines[2])
    val len = v[2].toLong()
    start += 100000000000000L
    for (i in 0 until len) {
        cout.print(GetChar(start + i))
    }

    cout.print(endl)
}

fun main()
{
    zanj0()

    val lines = ReadLines()

    Part1(lines)

    Part2(lines)

    cout.flush()
    timetaken()
}

/*
    GOLDEN RULES
    • Solutions are simple.
    • Proofs are simple.
    • Implementations are simple.
*/
