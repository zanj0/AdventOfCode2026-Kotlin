/*
    JAI JAGANNATH!
*/
//@Author : zanj0

package day04

import java.io.*
import java.math.BigInteger
import java.util.*
import kotlin.math.*

typealias ordered_set<T> = TreeSet<T>

val LOCAL = System.getProperty("LOCAL") != null  // ← enable locally via java -DLOCAL; off by default for AoC
val <A, B> Pair<A, B>.ff: A get() = first
val <A, B> Pair<A, B>.ss: B get() = second
fun <T> MutableList<T>.pb(x: T) = add(x)
const val MOD = 1000000007L
const val inf = 1000000000000000000L
fun ps(x: Double, y: Int) = "%.${y}f".format(x)
inline fun w(body: () -> Unit)
{
    var x = readInt()
    while (x-- > 0) body()
}
const val endl = "\n"
val START = System.nanoTime()
fun timetaken() = System.err.println("Time : " + (System.nanoTime() - START) / 1e6 + "ms")

typealias lli = Long

inline fun dbg(name: String, x: () -> Any?)
{
    if (LOCAL) System.err.println("[DBG] " + name + " = " + show(x()))
}

fun show(x: Any?): String
{
    if (x is Pair<*, *>) {
        return "(" + show(x.first) + "," + show(x.second) + ")"
    }
    if (x is List<*>) {
        val os = StringBuilder("[")
        for (i in x.indices) {
            if (i > 0) os.append(',')
            os.append(show(x[i]))
        }
        return os.append(']').toString()
    }
    if (x is Map<*, *>) {
        val os = StringBuilder("{")
        var first = true
        for (kv in x.entries) {
            if (!first) os.append(',')
            first = false
            os.append(show(kv.key)).append(':').append(show(kv.value))
        }
        return os.append('}').toString()
    }
    return x.toString()
}

lateinit var cin: BufferedReader
val cout = PrintWriter(BufferedOutputStream(System.out))
var tokens = StringTokenizer("")

fun readInt(): Int
{
    while (!tokens.hasMoreTokens()) tokens = StringTokenizer(cin.readLine())
    return tokens.nextToken().toInt()
}

// Fast IO setup, optionally redirects stdin to input.txt in LOCAL mode
fun zanj0()
{
    cin = BufferedReader(InputStreamReader(System.`in`))
    if (LOCAL) cin = BufferedReader(FileReader("input.txt"))
}

// --------------------------- String helpers ---------------------------

// Removes leading whitespace from string (in-place)
fun LTrim(s: StringBuilder)
{
    var i = 0
    while (i < s.length && s[i].isWhitespace())
        ++i
    s.delete(0, i)
}

// Removes trailing whitespace from string (in-place)
fun RTrim(s: StringBuilder)
{
    var i = s.length
    while (i > 0 && s[i - 1].isWhitespace())
        --i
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
    val ss = StringTokenizer(s)
    while (ss.hasMoreTokens())
        res.pb(ss.nextToken())
    return res
}

// Checks if s starts with prefix pref
fun StartsWith(s: String, pref: String): Boolean
{
    if (pref.length > s.length) return false
    return s.regionMatches(0, pref, 0, pref.length)
}

// Checks if s ends with suffix suf
fun EndsWith(s: String, suf: String): Boolean
{
    if (suf.length > s.length) return false
    return s.regionMatches(s.length - suf.length, suf, 0, suf.length)
}

// Replaces all occurrences of 'from' with 'to' in string
fun ReplaceAll(s: String, from: String, to: String): String
{
    if (from.isEmpty()) return s
    val res = StringBuilder(s)
    var pos = 0
    while (true) {
        pos = res.indexOf(from, pos)
        if (pos == -1) break
        res.replace(pos, pos + from.length, to)
        pos += to.length
    }
    return res.toString()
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
        val d: Int
        if ('0' <= c && c <= '9')
            d = c - '0'
        else if ('a' <= c && c <= 'z')
            d = c - 'a' + 10
        else if ('A' <= c && c <= 'Z')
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
    var cur: lli = 0
    var sign = 1
    var in_num = false
    for (i in 0..s.length) {
        val c = if (i < s.length) s[i] else ' '
        if (c == '-' && !in_num) {
            in_num = true
            sign = -1
            cur = 0
        } else if ('0' <= c && c <= '9') {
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

// Returns x^2 for generic numeric type
fun Sqr(x: Int) = x * x
fun Sqr(x: lli) = x * x
fun Sqr(x: Double) = x * x

// (a + b) mod m with proper handling of negatives
fun Add(a: lli, b: lli, m: lli): lli
{
    var a = a % m
    if (a < 0) a += m
    var b = b % m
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
    var a = a % m
    if (a < 0) a += m
    var e = e
    var r = 1 % m
    while (e > 0) {
        if ((e and 1L) == 1L) r = Mul(r, a, m)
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

fun Compute(s: String): lli
{
    val ret = s.length.toLong()
    val has = TreeMap<lli, Char>()
    for (len in 1L until s.length) {
        var ok = true
        for (i in s.indices) {
            if (!ok) break
            val idx: lli = i % len
            if (s[i] == '?') continue
            if (has.containsKey(idx) && has[idx] == s[i]) continue
            if (!has.containsKey(idx)) {
                has[idx] = s[i]
                continue
            }
            ok = false
        }
        has.clear()
        if (ok) return len
    }
    return ret
}

fun Part1(lines: MutableList<String>)
{
    cout.print("Part 1: ")

    var max_len: lli = 0
    for (it in lines) {
        max_len = max(max_len, it.length.toLong())
    }
    dbg("max_len") { max_len }
    var ret: lli = 0
    for (it in lines) {
        ret += Compute(it)
        dbg("it") { it }
        dbg("Compute(it)") { Compute(it) }
    }

    cout.print("$ret$endl")
}

fun Part2(lines: MutableList<String>)
{
    cout.print("Part 2: ")

    var s = ""
    for (it in lines)
        s += it

    cout.print("${Compute(s)}$endl")
}

fun main()
{
    zanj0()

    val lines = ReadLines()

    Part1(lines)

    Part2(lines)

    timetaken()
    cout.flush()
}

/*
    GOLDEN RULES
    • Solutions are simple.
    • Proofs are simple.
    • Implementations are simple.
*/
