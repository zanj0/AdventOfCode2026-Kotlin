/*
    JAI JAGANNATH!
*/
//@Author : zanj0

package day05

import java.io.*
import java.math.BigInteger
import java.util.*
import kotlin.math.*

typealias ordered_set<T> = TreeSet<T>

val LOCAL = System.getProperty("LOCAL") != null  // ← enable locally via java -DLOCAL; leave unset for AoC
val <A, B> Pair<A, B>.ff: A get() = first
val <A, B> Pair<A, B>.ss: B get() = second
fun <T> MutableList<T>.pb(x: T) = add(x)
const val MOD = 1000000007L
const val inf = 1000000000000000000L
fun ps(x: Double, y: Int) = String.format("%.${y}f", x)
inline fun w(block: () -> Unit)
{
    var x = cin.readLine()!!.trim().toInt()
    while (x-- > 0)
        block()
}
const val endl = "\n"
val startTime = System.nanoTime()
fun timetaken() = System.err.print("Time : " + (System.nanoTime() - startTime) / 1e6 + "ms\n")

typealias lli = Long

fun fmt(x: Any?): String
{
    return when (x) {
        is Pair<*, *> -> "(" + fmt(x.first) + "," + fmt(x.second) + ")"
        is Collection<*> -> x.joinToString(",", "[", "]") { fmt(it) }
        is Map<*, *> -> x.entries.joinToString(",", "{", "}") { fmt(it.key) + ":" + fmt(it.value) }
        else -> x.toString()
    }
}

fun dbg(name: String, x: Any?)
{
    if (LOCAL) System.err.print("[DBG] " + name + " = " + fmt(x) + '\n')
}

lateinit var cin: BufferedReader
val cout = PrintWriter(System.out)

// Fast IO setup, optionally redirects stdin to input.txt in LOCAL mode
fun zanj0()
{
    cin = if (LOCAL) File("input.txt").bufferedReader() else System.`in`.bufferedReader()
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
    val ss = StringTokenizer(s)
    while (ss.hasMoreTokens())
        res.pb(ss.nextToken())
    return res
}

// Checks if s starts with prefix pref
fun StartsWith(s: String, pref: String): Boolean
{
    if (pref.length > s.length) return false
    return s.startsWith(pref)
}

// Checks if s ends with suffix suf
fun EndsWith(s: String, suf: String): Boolean
{
    if (suf.length > s.length) return false
    return s.endsWith(suf)
}

// Replaces all occurrences of 'from' with 'to' in string
fun ReplaceAll(s: String, from: String, to: String): String
{
    if (from.isEmpty()) return s
    val sb = StringBuilder(s)
    var pos = 0
    while (sb.indexOf(from, pos).also { pos = it } != -1) {
        sb.replace(pos, pos + from.length, to)
        pos += to.length
    }
    return sb.toString()
}

// Joins list of lli into a single string separated by sep
fun Join(v: List<lli>, sep: String): String
{
    val out = StringBuilder()
    for (i in v.indices) {
        if (i > 0) out.append(sep)
        out.append(v[i])
    }
    return out.toString()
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
        val d: Int
        if (c in '0'..'9')
            d = c - '0'
        else if (c in 'a'..'z')
            d = c - 'a' + 10
        else if (c in 'A'..'Z')
            d = c - 'A' + 10
        else
            break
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

// Reads all lines from given stream into a list of strings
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
    var a = a
    var b = b
    if (b < 0) { a = -a; b = -b }
    if (a >= 0) return (a + b - 1) / b
    return a / b
}

// Returns floor(a / b) for integers
fun FloorDiv(a: lli, b: lli): lli
{
    var a = a
    var b = b
    if (b < 0) { a = -a; b = -b }
    if (a >= 0) return a / b
    return -((-a + b - 1) / b)
}

// Computes Manhattan distance between two integer points
fun Manhattan(a: Pair<lli, lli>, b: Pair<lli, lli>): lli
{
    return abs(a.ff - b.ff) + abs(a.ss - b.ss)
}

// Returns x^2 (overloads for Int, lli and Double)
fun Sqr(x: Int): Int
{
    return x * x
}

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
    var a = a
    var b = b
    a %= m
    if (a < 0) a += m
    b %= m
    if (b < 0) b += m
    a += b
    if (a >= m) a -= m
    return a
}

// (a * b) mod m using BigInteger intermediate
fun Mul(a: lli, b: lli, m: lli): lli
{
    val res = BigInteger.valueOf(a).multiply(BigInteger.valueOf(b)).mod(BigInteger.valueOf(m))
    return res.toLong()
}

// a^e mod m using fast exponentiation
fun FastPow(a: lli, e: lli, m: lli): lli
{
    var a = a
    var e = e
    a %= m
    if (a < 0) a += m
    var r = 1 % m
    while (e > 0) {
        if ((e and 1L) != 0L) r = Mul(r, a, m)
        a = Mul(a, a, m)
        e = e shr 1
    }
    return r
}

// GCD for lli (non-negative result)
fun GCD(a: lli, b: lli): lli
{
    var a = a
    var b = b
    if (a < 0) a = -a
    if (b < 0) b = -b
    while (b != 0L) {
        val t = a % b
        a = b
        b = t
    }
    return a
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
var keys = mutableListOf<String>()
val all = TreeSet<lli>()

fun ConvertToOctaBase(s: String): String
{
    var res = ""
    var num = s.toLong()
    if (num == 0L) return "0"
    var neg = false
    if (num < 0) { neg = true; num = -num }
    while (num != 0L) {
        res = ('0' + (num % 8).toInt()) + res
        num /= 8
    }
    if (neg) res = "-" + res
    return res
}

fun Operate(s: String, curr: String): String
{
    var s = s
    if (curr == "[oct]") {
        s = ConvertToOctaBase(s)
    } else if (curr == "[bksp]") {
        if (s.isNotEmpty()) s = s.dropLast(1)
        if (s.isEmpty()) s = "0"
    } else if (curr.count { it == '-' } > 0) {
        val arr = s.toCharArray()
        for (i in arr.indices) {
            if (arr[i] == curr[1]) arr[i] = curr[curr.length - 2]
        }
        s = String(arr)
        while (s.isNotEmpty() && s[0] == '0')
            s = s.dropLast(1)
        if (s.isEmpty()) s = "0"
    } else if (curr[1] == '*') {
        // multiply
        s = (s.toLong() * curr.substring(2, 3).toInt()).toString()
        if (s == "0") s = "0"
    } else if (curr[1] == '/') {

        s = (s.toLong() / curr.substring(2, 3).toInt()).toString()
        if (s == "0") s = "0"
    } else {
        if (s[0] == '0') {
            s = curr[1].toString()
        } else {
            s += curr[1]
        }
    }
    return s
}

fun Dfs(idx: lli, done: lli, now: String)
{
    var now = now

    all.add(now.toLong())

    for (it in keys) {
        val prev = now
        now = Operate(now, it)
        // cout.print(now + endl)
        if (done <= 2) Dfs(idx + 1, done + 1, now)
        now = prev
    }
}

fun Part1(lines: MutableList<String>)
{
    cout.print("Part 1: ")
    keys = SplitWS(lines[0])
    // dbg("keys", keys)
    Dfs(0, 0, "0")
    var ret = 0L
    for (it in all) {
        // cout.print(it.toString() + endl)
        ret += it
    }
    cout.print(ret.toString() + endl)
}

val all2 = TreeSet<lli>()

fun Dfs2(idx: lli, done: lli, now: String)
{
    var now = now
    if (all2.contains(now.toLong())) return
    all2.add(now.toLong())

    for (it in keys) {
        val prev = now
        now = Operate(now, it)
        // cout.print(now + endl)

        if (now.length <= 4) Dfs2(idx + 1, done + 1, now)
        now = prev
    }
}

fun Part2(lines: MutableList<String>)
{
    cout.print("Part 2: ")
    keys = SplitWS(lines[0])
    Dfs2(0, 0, "0")
    var ret = 0L
    for (it in all2) {
        // cout.print(it.toString() + endl)
        ret += it
    }
    cout.print(ret.toString() + endl)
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