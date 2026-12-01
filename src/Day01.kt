/*
    JAI JAGANNATH!
*/
//@Author : zanj0

import java.io.*
import java.lang.management.ManagementFactory
import java.math.BigInteger
import java.util.*
import kotlin.math.abs

class ordered_set<T : Comparable<T>> : Iterable<T>
{
    private inner class Node(val key: T)
    {
        val prio = rng.nextInt()
        var l: Node? = null
        var r: Node? = null
        var cnt = 1
    }

    private val rng = Random()
    private var root: Node? = null

    private fun cnt(t: Node?) = t?.cnt ?: 0

    private fun pull(t: Node)
    {
        t.cnt = 1 + cnt(t.l) + cnt(t.r)
    }

    private fun split(t: Node?, key: T): Pair<Node?, Node?>
    {
        if (t == null) return Pair(null, null)
        if (t.key < key) {
            val (a, b) = split(t.r, key)
            t.r = a
            pull(t)
            return Pair(t, b)
        }
        val (a, b) = split(t.l, key)
        t.l = b
        pull(t)
        return Pair(a, t)
    }

    private fun merge(a: Node?, b: Node?): Node?
    {
        if (a == null) return b
        if (b == null) return a
        if (a.prio > b.prio) {
            a.r = merge(a.r, b)
            pull(a)
            return a
        }
        b.l = merge(a, b.l)
        pull(b)
        return b
    }

    private fun erase(t: Node?, key: T): Node?
    {
        if (t == null) return null
        val c = key.compareTo(t.key)
        if (c == 0) return merge(t.l, t.r)
        if (c < 0) t.l = erase(t.l, key) else t.r = erase(t.r, key)
        pull(t)
        return t
    }

    val size: Int get() = cnt(root)

    operator fun contains(key: T): Boolean
    {
        var t = root
        while (t != null) {
            val c = key.compareTo(t.key)
            if (c == 0) return true
            t = if (c < 0) t.l else t.r
        }
        return false
    }

    fun insert(key: T): Boolean
    {
        if (key in this) return false
        val (a, b) = split(root, key)
        root = merge(merge(a, Node(key)), b)
        return true
    }

    fun erase(key: T): Boolean
    {
        if (key !in this) return false
        root = erase(root, key)
        return true
    }

    fun order_of_key(key: T): Int
    {
        var t = root
        var res = 0
        while (t != null) {
            if (t.key < key) {
                res += cnt(t.l) + 1
                t = t.r
            } else {
                t = t.l
            }
        }
        return res
    }

    fun find_by_order(k: Int): T?
    {
        var t = root
        var idx = k
        while (t != null) {
            val ls = cnt(t.l)
            if (idx < ls) {
                t = t.l
            } else if (idx == ls) {
                return t.key
            } else {
                idx -= ls + 1
                t = t.r
            }
        }
        return null
    }

    override fun iterator(): Iterator<T>
    {
        val res = ArrayList<T>(size)
        fun dfs(t: Node?)
        {
            if (t == null) return
            dfs(t.l)
            res.add(t.key)
            dfs(t.r)
        }
        dfs(root)
        return res.iterator()
    }
}

const val LOCAL = false // ← enable locally by setting true; keep false for AoC
val <A, B> Pair<A, B>.ff get() = first
val <A, B> Pair<A, B>.ss get() = second
fun <T> MutableList<T>.pb(x: T) = add(x)
const val MOD = 1000000007
const val inf = 1000000000000000000L
fun ps(x: Double, y: Int): String = String.format(Locale.US, "%.${y}f", x)
inline fun w(block: () -> Unit)
{
    var x = cin.readLine().trim().toInt()
    while (x-- > 0) block()
}
const val endl = "\n"
val timetaken: Unit
    get()
    {
        cerr.println("Time : " + ManagementFactory.getRuntimeMXBean().uptime + "ms")
    }

typealias lli = Long

lateinit var cin: BufferedReader
lateinit var cout: PrintWriter
val cerr: PrintStream = System.err

infix fun PrintWriter.shl(x: Any?): PrintWriter
{
    print(x)
    return this
}

fun Show(x: Any?): String
{
    val os = StringBuilder()
    when (x) {
        is Pair<*, *> -> os.append('(').append(Show(x.first)).append(',').append(Show(x.second)).append(')')
        is List<*> -> {
            os.append('[')
            for (i in x.indices) {
                if (i > 0) os.append(',')
                os.append(Show(x[i]))
            }
            os.append(']')
        }
        is Map<*, *> -> {
            os.append('{')
            var first = true
            for ((k, v) in x) {
                if (!first) os.append(',')
                first = false
                os.append(Show(k)).append(':').append(Show(v))
            }
            os.append('}')
        }
        else -> os.append(x)
    }
    return os.toString()
}

fun dbg(name: String, x: Any?)
{
    if (LOCAL) cerr.println("[DBG] $name = ${Show(x)}")
}

// Fast IO setup, optionally redirects stdin to input.txt in LOCAL mode
fun zanj0()
{
    cin = BufferedReader(InputStreamReader(System.`in`))
    cout = PrintWriter(BufferedWriter(OutputStreamWriter(System.out)))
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
    val sb = StringBuilder(s)
    LTrim(sb)
    RTrim(sb)
    return sb.toString()
}

// Splits string by a single character delimiter
fun Split(s: String, delim: Char): MutableList<String>
{
    val res = ArrayList<String>()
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
    val res = ArrayList<String>()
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
    var pos = sb.indexOf(from)
    while (pos != -1) {
        sb.replace(pos, pos + from.length, to)
        pos = sb.indexOf(from, pos + to.length)
    }
    return sb.toString()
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
        val d = if (c in '0'..'9')
            c - '0'
        else if (c in 'a'..'z')
            c - 'a' + 10
        else if (c in 'A'..'Z')
            c - 'A' + 10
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
    val res = ArrayList<lli>()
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

// Reads all lines from given stream into List<String>
fun ReadLines(input: BufferedReader = cin): MutableList<String>
{
    val lines = ArrayList<String>()
    while (true) {
        val s = input.readLine() ?: break
        lines.pb(s)
    }
    return lines
}

// Splits lines into blocks separated by blank lines
fun SplitBlocks(lines: List<String>): MutableList<MutableList<String>>
{
    val blocks = ArrayList<MutableList<String>>()
    val cur = ArrayList<String>()
    for (ln in lines) {
        if (ln.isEmpty()) {
            if (cur.isNotEmpty()) {
                blocks.pb(ArrayList(cur))
                cur.clear()
            }
        } else {
            cur.pb(ln)
        }
    }
    if (cur.isNotEmpty()) blocks.pb(ArrayList(cur))
    return blocks
}

// --------------------------- Math helpers ---------------------------

// Returns ceil(a / b) for integers
fun CeilDiv(a: lli, b: lli): lli
{
    var x = a
    var y = b
    if (y < 0) { x = -x; y = -y }
    if (x >= 0) return (x + y - 1) / y
    return x / y
}

// Returns floor(a / b) for integers
fun FloorDiv(a: lli, b: lli): lli
{
    var x = a
    var y = b
    if (y < 0) { x = -x; y = -y }
    if (x >= 0) return x / y
    return -((-x + y - 1) / y)
}

// Computes Manhattan distance between two integer points
fun Manhattan(a: Pair<lli, lli>, b: Pair<lli, lli>): lli
{
    return abs(a.ff - b.ff) + abs(a.ss - b.ss)
}

// Returns x^2 for generic numeric type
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

// (a * b) mod m using a BigInteger intermediate
fun Mul(a: lli, b: lli, m: lli): lli
{
    var res = BigInteger.valueOf(a).multiply(BigInteger.valueOf(b)).rem(BigInteger.valueOf(m)).toLong()
    if (res < 0) res += m
    return res
}

// a^e mod m using fast exponentiation
fun FastPow(a: lli, e: lli, m: lli): lli
{
    var x = a % m
    if (x < 0) x += m
    var n = e
    var r = 1 % m
    while (n > 0) {
        if (n and 1L == 1L) r = Mul(r, x, m)
        x = Mul(x, x, m)
        n = n shr 1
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

fun Part1(lines: List<String>)
{
    cout shl "Part 1: "
    val cnt = TreeMap<String, Int>()
    for (it in lines) {
        cnt.merge(it, 1, Int::plus)
    }

    val v = ArrayList<Pair<Int, String>>()
    for (it in cnt) {
        v.pb(it.value to it.key)
    }
    v.sortWith(compareBy<Pair<Int, String>>({ it.ff }, { it.ss }).reversed())
    // dbg("v", v)
    cout shl v[0].ss.toLong() * v[1].ss.toLong() * v[2].ss.toLong() shl endl
}

fun Part2(lines: List<String>)
{
    cout shl "Part 2: "
    val cnt = TreeMap<String, Int>()
    for (it in lines) {
        cnt.merge(it, 1, Int::plus)
    }

    val v = ArrayList<Pair<Int, String>>()
    for (it in cnt) {
        v.pb(it.value to it.key)
    }
    v.sortWith(compareBy({ it.ff }, { it.ss }))
    // dbg("v", v)
    cout shl v[0].ss.toLong() * v[1].ss.toLong() * v[2].ss.toLong() shl endl
}

fun main()
{
    zanj0()

    val lines = ReadLines()

    Part1(lines)

    Part2(lines)

    timetaken
    cout.flush()
}

/*
    GOLDEN RULES
    • Solutions are simple.
    • Proofs are simple.
    • Implementations are simple.
*/
