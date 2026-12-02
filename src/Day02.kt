/*
    JAI JAGANNATH!
*/
//@Author : zanj0

package day02

import java.io.BufferedReader
import java.io.File
import java.io.PrintWriter
import java.math.BigInteger
import java.util.TreeMap
import java.util.TreeSet
import kotlin.math.abs
import kotlin.math.max

typealias ordered_set<T> = TreeSet<T>

val LOCAL = System.getProperty("LOCAL") != null  // ← enable locally via java -DLOCAL; leave unset for AoC
val <A, B> Pair<A, B>.ff: A get() = first
val <A, B> Pair<A, B>.ss: B get() = second
fun <T> MutableList<T>.pb(x: T) { add(x) }
const val MOD: lli = 1000000007
const val inf: lli = 1000000000000000000L
fun ps(x: Double, y: Int): String = "%.${y}f".format(x)
inline fun w(block: () -> Unit)
{
    var x = cin.readLine()!!.trim().toInt()
    while (x-- > 0) block()
}
const val endl = "\n"
val START_TIME = System.nanoTime()
fun timetaken()
{
    System.err.print("Time : " + (System.nanoTime() - START_TIME) / 1e6 + "ms\n")
}

typealias lli = Long

fun Fmt(x: Any?): String = when (x) {
    is Pair<*, *> -> "(" + Fmt(x.first) + "," + Fmt(x.second) + ")"
    is List<*> -> x.joinToString(",", "[", "]") { Fmt(it) }
    is Map<*, *> -> x.entries.joinToString(",", "{", "}") { Fmt(it.key) + ":" + Fmt(it.value) }
    else -> x.toString()
}

fun dbg(name: String, x: Any?)
{
    if (LOCAL) System.err.print("[DBG] " + name + " = " + Fmt(x) + "\n")
}

var cin: BufferedReader = System.`in`.bufferedReader()
val cout = PrintWriter(System.out.bufferedWriter())

// Fast IO setup, optionally redirects stdin to input.txt in LOCAL mode
fun zanj0()
{
    if (LOCAL) cin = File("input.txt").bufferedReader()
}

// --------------------------- String helpers ---------------------------

// Removes leading whitespace from string (in-place)
fun LTrim(s: StringBuilder)
{
    var i = 0
    while (i < s.length && s[i].isWhitespace()) i++
    s.delete(0, i)
}

// Removes trailing whitespace from string (in-place)
fun RTrim(s: StringBuilder)
{
    var i = s.length
    while (i > 0 && s[i - 1].isWhitespace()) i--
    s.setLength(i)
}

// Returns a copy of string with leading and trailing spaces removed
fun Trim(s: String): String
{
    val t = StringBuilder(s)
    LTrim(t)
    RTrim(t)
    return t.toString()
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
    for (cur in s.split(Regex("\\s+")))
        if (cur.isNotEmpty()) res.pb(cur)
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
    val t = StringBuilder(s)
    var pos = t.indexOf(from, 0)
    while (pos != -1) {
        t.replace(pos, pos + from.length, to)
        pos += to.length
        pos = t.indexOf(from, pos)
    }
    return t.toString()
}

// Joins vector of lli into a single string separated by sep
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
fun ExtractAllNums(s: String): MutableList<lli>
{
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

// Reads all lines from given stream into vector<string>
fun ReadLines(input: BufferedReader = cin): MutableList<String>
{
    val lines = mutableListOf<String>()
    while (true) {
        val s = input.readLine() ?: break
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
    if (b < 0) return CeilDiv(-a, -b)
    if (a >= 0) return (a + b - 1) / b
    return a / b
}

// Returns floor(a / b) for integers
fun FloorDiv(a: lli, b: lli): lli
{
    if (b < 0) return FloorDiv(-a, -b)
    if (a >= 0) return a / b
    return -((-a + b - 1) / b)
}

// Computes Manhattan distance between two integer points
fun Manhattan(a: Pair<lli, lli>, b: Pair<lli, lli>): lli
{
    return abs(a.ff - b.ff) + abs(a.ss - b.ss)
}

// Returns x^2 for numeric types
fun Sqr(x: Int): Int = x * x
fun Sqr(x: lli): lli = x * x
fun Sqr(x: Double): Double = x * x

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

// (a * b) mod m using BigInteger intermediate
fun Mul(a: lli, b: lli, m: lli): lli
{
    return BigInteger.valueOf(a).multiply(BigInteger.valueOf(b)).mod(BigInteger.valueOf(m)).toLong()
}

// a^e mod m using fast exponentiation
fun FastPow(a: lli, e: lli, m: lli): lli
{
    var x = a % m
    if (x < 0) x += m
    var p = e
    var r = 1 % m
    while (p > 0) {
        if ((p and 1L) == 1L) r = Mul(r, x, m)
        x = Mul(x, x, m)
        p = p shr 1
    }
    return r
}

// GCD for lli (non-negative result)
fun GCD(a: lli, b: lli): lli
{
    var x = abs(a)
    var y = abs(b)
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

// --------------------------- Algorithm helpers ---------------------------

// Rearranges list into the next lexicographic permutation (like std::next_permutation)
fun <T> NextPermutation(a: MutableList<T>, cmp: Comparator<in T>): Boolean
{
    var i = a.size - 2
    while (i >= 0 && cmp.compare(a[i], a[i + 1]) >= 0)
        i--
    if (i < 0) {
        a.reverse()
        return false
    }
    var j = a.size - 1
    while (cmp.compare(a[j], a[i]) <= 0)
        j--
    a[i] = a[j].also { a[j] = a[i] }
    a.subList(i + 1, a.size).reverse()
    return true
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
const val s = "roygbv"

fun Part1(lines: List<String>)
{
    cout.print("Part 1: ")
    var ret: lli = 0

    for (it in lines) {
        var i: lli = 0
        for (it2 in it) {
            // val start = s[i.toInt()] != it2
            i++
            i %= s.length
            while (s[i.toInt()] != it2) {
                i++
                ret++
                i %= s.length
            }

            ret += 1
            // dbg("ret", ret)
            // dbg("it2", it2)
        }
    }

    cout.print("$ret$endl")
}

fun GetScore(x: String): lli
{
    var ret: lli = 0

    var i: lli = 0
    for (it2 in x) {
        // val start = s[i.toInt()] != it2
        i++
        i %= s.length
        while (s[i.toInt()] != it2) {
            i++
            ret++
            i %= s.length
        }

        ret += 1
        // dbg("ret", ret)
        // dbg("it2", it2)
    }
    return ret
}

fun Compress(x: String): TreeMap<Char, lli>
{

    val ret = TreeMap<Char, lli>()
    for (it in x) {
        ret[it] = (ret[it] ?: 0L) + 1
    }
    return ret
}

fun CreateString(x: List<Pair<Char, lli>>): String
{
    val ret = StringBuilder()
    for (it in x) {
        for (i in 0L until it.ss) {
            ret.append(it.ff)
        }
    }
    return ret.toString()
}

fun Part2(lines: MutableList<String>)
{
    cout.print("Part 2: ")
    val cmp = compareBy<Pair<Char, lli>>({ it.ff }, { it.ss })
    for (idx in lines.indices) {
        var ret: lli = 0

        val comp = Compress(lines[idx])
        val x = comp.toList().toMutableList()
        x.sortWith(cmp)

        do {
            lines[idx] = CreateString(x)
            ret = max(ret, GetScore(lines[idx]))
        } while (NextPermutation(x, cmp))
        cout.print("$ret$endl")
    }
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
