/*
    JAI JAGANNATH!
*/
//@Author : zanj0

package day06

import java.io.*
import java.math.BigInteger
import java.util.*
import kotlin.math.*

typealias ordered_set<T> = TreeSet<T>

val LOCAL = System.getProperty("LOCAL") != null  // ← enable locally via java -DLOCAL; leave unset for AoC
val <A, B> Pair<A, B>.ff: A get() = first
val <A, B> Pair<A, B>.ss: B get() = second
val <K, V> Map.Entry<K, V>.ff: K get() = key
val <K, V> Map.Entry<K, V>.ss: V get() = value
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
fun MakeGraph(lines: MutableList<String>): TreeMap<String, MutableList<String>>
{
    val ret = TreeMap<String, MutableList<String>>()
    for (it in lines) {
        val split_1 = Split(it, ',')
        val init_s = Split(split_1[0], '-')
        ret.getOrPut(init_s[0]) { mutableListOf() }.pb(init_s[1])
        ret.getOrPut(init_s[1]) { mutableListOf() }.pb(init_s[0])
        for (i in 1 until split_1.size) {
            ret.getOrPut(init_s[0]) { mutableListOf() }.pb(split_1[i])
            ret.getOrPut(split_1[i]) { mutableListOf() }.pb(init_s[0])
        }
    }

    return ret
}

fun DistanceBetween2Nodes(a: String, b: String, graph: TreeMap<String, MutableList<String>>): Int
{
    val q: Queue<Pair<String, Int>> = LinkedList()
    q.add(Pair(a, 0))
    val visited = TreeMap<String, Boolean>()
    visited[a] = true
    while (q.isNotEmpty()) {
        val curr = q.poll()
        if (curr.first == b) {
            return curr.second
        }
        for (it in graph.getValue(curr.first)) {
            if (!visited.containsKey(it)) {
                visited[it] = true
                q.add(Pair(it, curr.second + 1))
            }
        }
    }
    return -1
}

fun Bfs(node: String, steps: Int, graph: TreeMap<String, MutableList<String>>): TreeSet<String>
{
    val visited = TreeSet<String>()
    val q: Queue<Pair<String, Int>> = LinkedList()

    q.add(Pair(node, 0))
    visited.add(node)
    while (q.isNotEmpty()) {
        val curr = q.poll()
        if (curr.second == steps) {
            visited.add(curr.first)
            continue
        }
        for (it in graph.getValue(curr.first)) {
            if (visited.contains(it)) continue
            q.add(Pair(it, curr.second + 1))
            visited.add(it)
        }
    }

    return visited
}

fun Part1(lines: MutableList<String>)
{
    cout.print("Part 1: ")
    val graph = MakeGraph(lines)

    val in_degree = TreeMap<String, Int>()

    for (it in graph) {
        for (child in it.ss) {
            if (!in_degree.containsKey(child)) {
                in_degree[child] = 0
            }
            in_degree[child] = in_degree.getValue(child) + 1
        }
    }

    val corner_in_degree = 2
    val corners = mutableListOf<String>()
    for (it in graph) {
        if (it.ss.size == corner_in_degree) {
            corners.pb(it.ff)
        }
    }
    var size_sq = Int.MAX_VALUE
    for (i in 1 until corners.size) {
        size_sq = min(size_sq, DistanceBetween2Nodes(corners[0], corners[i], graph))
    }
    val visit_cnt = TreeMap<String, Int>()
    for (it in corners) {
        val visited = Bfs(it, size_sq, graph)
        for (node in visited) {
            visit_cnt[node] = visit_cnt.getOrDefault(node, 0) + 1
        }
    }

    var max_visited = 0
    for (it in visit_cnt) {
        max_visited = max(max_visited, it.ss)
    }
    for (it in visit_cnt) {
        if (it.ss == max_visited) {
            cout.print(it.ff + " ")
        }
    }
    cout.print(endl)
}

fun ConstructGrid(graph: TreeMap<String, MutableList<String>>, node: String): MutableList<MutableList<String>>
{
    val ret = mutableListOf<MutableList<String>>()

    val first_row = mutableListOf<String>()

    var now = node
    first_row.pb(now)
    var prev = ""
    val visited = TreeSet<String>()
    while (true) {
        var nxt = "-1"
        for (it in graph.getValue(now)) {
            if (it != prev && graph.getValue(it).size < 4) {
                nxt = it
                prev = now
                break
            }
        }

        if (nxt == "-1") break
        first_row.pb(nxt)
        now = nxt
        if (graph.getValue(now).size == 2) break
    }
    ret.pb(first_row)
    for (it in first_row)
        visited.add(it)
    while (true) {
        val nxt_row = mutableListOf<String>()

        for (it in ret.last()) {

            for (child in graph.getValue(it)) {

                if (!visited.contains(child)) {
                    nxt_row.pb(child)
                    visited.add(child)
                    break
                }
            }
        }

        if (nxt_row.isEmpty()) break
        ret.pb(nxt_row)
    }

    return ret
}

fun RotateGrid(grid: MutableList<MutableList<String>>)
{
    val n = grid.size
    val m = grid[0].size
    val new_grid = MutableList(m) { MutableList(n) { "" } }
    for (i in 0 until n) {
        for (j in 0 until m) {
            new_grid[j][n - 1 - i] = grid[i][j]
        }
    }
    grid.clear()
    grid.addAll(new_grid)
}

fun FlipGrid(grid: MutableList<MutableList<String>>)
{

    for (i in 0 until grid.size) {
        grid[i].reverse()
    }
}

fun Part2(lines: MutableList<String>)
{
    cout.print("Part 2: ")

    val graph = MakeGraph(lines)

    val in_degree = TreeMap<String, Int>()

    for (it in graph) {
        for (child in it.ss) {
            if (!in_degree.containsKey(child)) {
                in_degree[child] = 0
            }
            in_degree[child] = in_degree.getValue(child) + 1
        }
    }

    val corner_in_degree = 2
    val corners = mutableListOf<String>()

    for (it in graph) {
        if (it.ss.size == corner_in_degree) {
            corners.pb(it.ff)
        }
    }
    // dbg("corners", corners)
    var size_sq = Int.MAX_VALUE
    for (i in 1 until corners.size) {
        size_sq = min(size_sq, DistanceBetween2Nodes(corners[0], corners[i], graph))
    }

    val grid = ConstructGrid(graph, corners[0])

    val anchors = mutableListOf(
        Pair("1", Pair(47, 30)), Pair("2", Pair(29, 59)), Pair("3", Pair(56, 35)))

    for (turns in 0 until 8) {
        if (turns == 4) FlipGrid(grid)

        val pos = TreeMap<String, Pair<Int, Int>>()

        for (i in 0 until grid.size) {
            for (j in 0 until grid[i].size) {
                pos[grid[i][j]] = Pair(i, j)
            }
        }

        val check = { val_1: Int, val_2: Int ->
            var val_1 = val_1
            var val_2 = val_2
            val a = val_1.toString()
            val b = val_2.toString()

            val curr_dx = pos.getValue(a).ff - pos.getValue(b).ff
            val curr_dy = pos.getValue(a).ss - pos.getValue(b).ss
            val_1--
            val_2--
            val anchor_dx = -anchors[val_2].ss.ff + anchors[val_1].ss.ff
            val anchor_dy = -anchors[val_2].ss.ss + anchors[val_1].ss.ss
            curr_dx == anchor_dx && curr_dy == anchor_dy
        }

        val ok = check(1, 2) && check(2, 3) && check(3, 1)

        if (ok) {
            val r = anchors[0].ss.ff + pos.getValue("2026").ff - pos.getValue("1").ff
            val c = anchors[0].ss.ss + pos.getValue("2026").ss - pos.getValue("1").ss
            cout.print(r.toString() + "," + c)
            break
        }

        RotateGrid(grid)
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
