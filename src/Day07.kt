/*
    JAI JAGANNATH!
*/
//@Author : zanj0

package day07

import java.io.BufferedOutputStream
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.io.PrintWriter
import java.math.BigInteger
import java.util.TreeMap
import kotlin.math.abs

val LOCAL = System.getProperty("LOCAL") != null // ← enable locally via java -DLOCAL; keep it off for AoC
val <A, B> Pair<A, B>.ff: A get() = first
val <A, B> Pair<A, B>.ss: B get() = second
val <K, V> Map.Entry<K, V>.ff: K get() = key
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
val rules = TreeMap<String, List<String>>()
val dp = TreeMap<String, Pair<lli, lli>>()

fun Dfs(node: String): Pair<lli, lli>
{
    if (dp.containsKey(node)) return dp[node]!!
    val ret: Pair<lli, lli>
    val rule = rules[node]!!
    if (rule[2] == "at") {
        val nums = ExtractAllNums(rule[3])
        return Pair(nums[0], nums[1])

    } else if (rule[2] == "between") {
        val a = Dfs(rule[3])
        val b = Dfs(rule[5])
        ret = Pair((a.ff + b.ff) / 2, (b.ss + a.ss) / 2)
    } else {
        val nums = ExtractAllNums(rule[2])
        val a = Dfs(rule[4])
        ret = Pair((a.ff + nums[0]), (a.ss + nums[1]))
    }
    dp[node] = ret
    return ret
}

fun Part1(lines: List<String>)
{
    cout.print("Part 1: ")

    for (it in lines) {
        val x = SplitWS(it)
        rules[x[0]] = x
    }
    val node = "SHOVEL"
    val ret = Dfs(node)

    cout.print("${ret.ff},${ret.ss}$endl")
}

/*
    Modeling the statements to equations

    X is at 123,456
    X = (123, 456)

    B is +17,-161 from A
    B - A = (17, -161)

    Z is between X and Y
    Z - X = Y - Z
    Z = (X + Y) / 2
    2*Z - X - Y = 0

*/

data class Fraction(val num: lli = 0, val den: lli = 1)

fun MakeFraction(num: lli, den: lli = 1): Fraction
{
    val g = GCD(abs(num), abs(den))
    var n = num / g
    var d = den / g
    if (d < 0) {
        n = -n
        d = -d
    }
    return Fraction(n, d)
}

operator fun Fraction.plus(b: Fraction): Fraction
{
    val num = this.num * b.den + b.num * this.den
    val den = this.den * b.den
    return MakeFraction(num, den)
}

operator fun Fraction.minus(b: Fraction): Fraction
{
    val num = this.num * b.den - b.num * this.den
    val den = this.den * b.den
    return MakeFraction(num, den)
}

operator fun Fraction.times(b: Fraction): Fraction
{
    val num = this.num * b.num
    val den = this.den * b.den
    return MakeFraction(num, den)
}

operator fun Fraction.div(b: Fraction): Fraction
{
    val num = this.num * b.den
    val den = this.den * b.num
    return MakeFraction(num, den)
}

class GaussElimination(rhs_cnt: Int = 1)
{
    private class Page
    {
        val coeff = TreeMap<String, Fraction>()
        var rhs = mutableListOf<Fraction>()
    }

    private val rhs_count = rhs_cnt
    private val note_book = TreeMap<String, Page>()

    private fun AddTerm(coeff: TreeMap<String, Fraction>, c: String, value: Fraction)
    {
        val curr = if (coeff.containsKey(c)) coeff[c]!! else MakeFraction(0)
        coeff[c] = curr + value
        if (coeff[c]!!.num == 0L) coeff.remove(c)
    }

    fun AddEquation(terms: List<Pair<String, lli>>, rhs: List<lli>)
    {
        // Write the equation as a page.
        val eq = Page()
        eq.rhs = MutableList(rhs_count) { Fraction() }

        for (it in terms) {
            AddTerm(eq.coeff, it.ff, MakeFraction(it.ss))
        }
        for (i in 0 until rhs_count) {
            eq.rhs[i] = MakeFraction(rhs[i])
        }

        // Substitue what's already known
        val known = mutableListOf<String>()
        for (it in terms) {
            if (note_book.containsKey(it.ff)) {
                known.pb(it.ff)
            }
        }

        for (it in known) {
            val has = eq.coeff[it] ?: Fraction()
            eq.coeff.remove(it)
            val p = note_book[it]!!
            for (it2 in p.coeff) {
                if (it2.ff == it) continue
                AddTerm(eq.coeff, it2.ff, MakeFraction(-1) * has * it2.ss)
            }
            for (i in 0 until rhs_count) {
                eq.rhs[i] = eq.rhs[i] - has * p.rhs[i]
            }
        }
        if (eq.coeff.isEmpty()) return // Variable resolved

        // Make a new page
        val key = eq.coeff.firstKey()
        val has = eq.coeff[key]!!
        for (it in eq.coeff) {
            it.ss = it.ss / has
        }
        for (i in 0 until rhs_count) {
            eq.rhs[i] = eq.rhs[i] / has
        }

        for (it in note_book) {
            val other = it.ss
            if (!other.coeff.containsKey(key)) continue
            val has = other.coeff[key]!!
            for (it2 in eq.coeff) {
                if (it2.ff == key) continue
                AddTerm(other.coeff, it2.ff, MakeFraction(-1) * has * it2.ss)
            }
            for (i in 0 until rhs_count) {
                other.rhs[i] = other.rhs[i] - has * eq.rhs[i]
            }
            other.coeff.remove(key)
        }
        note_book[key] = eq
    }

    fun IsFixed(name: String): Boolean
    {
        return note_book.containsKey(name) && note_book[name]!!.coeff.size == 1
    }

    fun GetValue(name: String, idx: Int = 0): Fraction
    {
        return note_book[name]!!.rhs[idx]
    }
}

fun Part2(lines: List<String>)
{
    cout.print("Part 2: ")
    val solver = GaussElimination(2)

    for (it in lines) {
        val x = SplitWS(it)

        if (x[2] == "at") {
            val nums = ExtractAllNums(x[3])
            solver.AddEquation(listOf(Pair(x[0], 1L)), nums)
        } else if (x[2] == "between") {
            solver.AddEquation(listOf(Pair(x[0], 2L), Pair(x[3], -1L), Pair(x[5], -1L)), listOf(0L, 0L))

        } else {
            val nums = ExtractAllNums(x[2])
            solver.AddEquation(listOf(Pair(x[0], 1L), Pair(x[4], -1L)), nums)
        }
    }

    val node = "X"
    check(solver.IsFixed(node))
    cout.print("${solver.GetValue(node, 0).num},${solver.GetValue(node, 1).num}$endl")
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
