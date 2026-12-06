"""Which technique pages list which problems.

A problem goes on a page when one of its own pattern labels, or one of its approach names, matches the page's rule.
Both describe the code in this repo, not LeetCode's tags, so a page only lists problems whose solution uses the idea.
"""
import re

PAGES = {
    # page: (title, one-line summary, regex over "label" and "approach name" text, lowercased, spaces as dashes)
    "two-pointers": ("Two pointers", "Two indexes move through sorted data or from both ends, so a pair search is one pass.",
                     r"two-pointer|fast-slow|fast-and-slow|both-ends|from-both-ends|opposite-ends|merge-two|tortoise"),
    "sliding-window": ("Sliding window", "Grow the right edge, shrink the left edge while a rule breaks; every window is seen once.",
                       r"sliding-window|window"),
    "prefix-sums": ("Prefix sums and difference arrays", "Store running totals so any range sum is one subtraction.",
                    r"prefix-sum|prefix-xor|prefix-count|difference-array|running-sum|running-total|suffix-sum|prefix-and-suffix|prefix-max|prefix-min"),
    "binary-search": ("Binary search", "Halve the search range each step; also works on the answer when 'can we do it with x?' is monotone.",
                      r"binary-search|bisect|lower-bound|upper-bound|search-the-answer|search-on-the-answer"),
    "monotonic-stack": ("Monotonic stack and queue", "Keep a stack (or deque) in sorted order to find the next bigger or smaller value for every index in O(n).",
                        r"monotonic|next-greater|next-smaller|previous-smaller|previous-greater|nearest-smaller|nearest-greater"),
    "stack": ("Stack", "Last in, first out: matching brackets, undoing steps, and evaluating expressions.",
              r"(^|-)stack(-|$)|parenthes|bracket|recursive-descent|expression"),
    "heap": ("Heap (priority queue)", "Always take the smallest (or largest) item next in O(log n).",
             r"heap|priority-queue|top-k|k-smallest|k-largest|k-way"),
    "hashing": ("Hash maps and sets", "Remember what you have seen so a lookup costs O(1).",
                r"hash|seen-set|set-lookup|count-letters|count-values|count-distinct|frequency|counter|group-by|group-positions"),
    "union-find": ("Union-find", "Merge groups and ask 'same group?' in almost O(1).",
                   r"union-find|dsu|disjoint-set"),
    "bfs": ("Breadth-first search", "Explore by distance, one layer at a time; gives shortest paths when every step costs 1.",
            r"bfs|breadth-first|multi-source|level-order|by-level"),
    "backtracking": ("Depth-first search and backtracking", "Try a choice, go deeper, undo it, try the next one.",
                     r"backtrack|dfs|depth-first|flood-fill|try-every-subset|all-subsets|permutation|pruning"),
    "shortest-paths": ("Shortest paths", "Dijkstra, Bellman-Ford, Floyd-Warshall: cheapest routes in weighted graphs.",
                       r"dijkstra|bellman|floyd|shortest-path|spfa|0-1-bfs|event-driven"),
    "topological-sort": ("Topological sort", "Order the nodes of a DAG so every edge points forward (Kahn's algorithm).",
                         r"topolog|kahn|in-degree|indegree|(^|-)dag(-|$)"),
    "trees": ("Trees", "Recursion over a node and its subtrees: traversals, tree DP, lowest common ancestor, rerooting.",
              r"(?<!segment-)(?<!fenwick-)(?<!prefix-)(?<!indexed-)(?<!-bit-)tree|bst|lca|lowest-common|reroot|euler-tour|subtree|binary-lifting"),
    "dynamic-programming": ("Dynamic programming", "Write the answer for a big input in terms of answers for smaller ones, and store them.",
                            r"(^|-)dp(-|$)|dynamic-programming|knapsack|memo|digit-dp|bitmask-dp|interval-dp|recurrence"),
    "greedy": ("Greedy", "Make the locally best choice and prove an exchange argument shows it is never worse.",
               r"greedy|exchange-argument|take-the-best|largest-first|smallest-first"),
    "intervals": ("Intervals and sweep line", "Sort start and end events, then scan them in order.",
                  r"interval(?!-overlap-in-each)|sweep|merge-ranges|meeting|calendar|booking"),
    "range-query-trees": ("Segment trees, Fenwick trees and sparse tables", "Answer range queries with updates in O(log n).",
                          r"segment-tree|fenwick|binary-indexed|sparse-table|range-query"),
    "trie": ("Trie", "A tree of prefixes: word lookups and bitwise best-XOR searches.",
             r"trie|prefix-tree"),
    "bit-manipulation": ("Bit manipulation", "Use the binary form of numbers: masks, XOR tricks, counting bits.",
                         r"(^|-)bits?(-|$)|bitwise|xor|mask|popcount|per-bit|sum-over-subsets"),
    "number-theory": ("Math and number theory", "GCD, primes, modular arithmetic, combinatorics and closed formulas.",
                      r"gcd|prime|sieve|modular|mod-|modulo|combinator|binomial|factorial|divisor|lcm|fast-power|power-of|matrix-exponent|formula|math|parity|stars-and-bars|inclusion-exclusion|mobius"),
    "digits": ("Digits and number bases", "Work with a number one digit at a time.",
               r"digit|base-conversion|base-|radix"),
    "strings": ("String algorithms", "KMP, Z-function, rolling hash, Manacher and other ways to compare text fast.",
                r"kmp|z-function|z-algorithm|rolling-hash|manacher|palindrom|suffix-array|string-matching|string-hash"),
    "linked-lists": ("Linked lists", "Pointer surgery with a dummy head, and fast and slow pointers.",
                     r"linked-list|dummy-head|list-node|reverse-in-place"),
    "graphs": ("Graph structure", "Cycles, bipartite checks, bridges, components and Euler paths.",
               r"graph|bipartite|cycle-detection-directed|directed-cycle|undirected-cycle|bridge|tarjan|scc|strongly-connected|euler-path|connected-components|components"),
    "design": ("Designing a data structure", "Pick the inner structures so every method meets its time limit.",
               r"design|data-structure|lru|lfu|iterator"),
    "simulation": ("Simulation", "Follow the rules step by step, keeping only the state you need.",
                   r"simulat|follow-the-rules|step-by-step"),
    "geometry": ("Geometry", "Points, lines and areas in whole numbers: cross products, distances, convex hulls.",
                 r"geometry|cross-product|convex|coordinate|area|distance-squared|slope"),
    "sorting": ("Sorting", "Sort first so that equal or close values sit next to each other.",
                r"sort|order-statistics|quickselect|counting-sort|bucket"),
    "matrices": ("Grids and matrices", "Walk a 2D grid by rows, columns, spirals or diagonals with direction arrays.",
                 r"matrix|grid|spiral|row-and-column|direction|diagonal|transpose|rotate"),
    "string-processing": ("String processing", "Parse, split, normalise and rebuild text one character or word at a time.",
                          r"string|char|letter|parse|pars|word|ascii|normalis|token|split|replace|mapping|bijection|subsequence"),
    "brute-force": ("Try everything", "When the input is small, check every pair, subarray or choice directly.",
                    r"try-every|try-each|check-every|brute|enumerat|every-pair|every-subarray|grow-every"),
    "one-pass": ("One pass and counting", "Scan once, keep a few counters, and read the answer off at the end.",
                 r"one-pass|count|scan|compare-neighbours|run-length|observation|case-analysis|construction|lookup-table|place-by-index|work-backwards"),
}


def words(meta: dict) -> list[str]:
    out = [p.lower() for p in meta.get("patterns", [])]
    out += [re.sub(r"[^a-z0-9]+", "-", a.get("name", "").lower()) for a in meta.get("approaches", [])]
    return out


def pages_for(meta: dict) -> list[str]:
    ws = words(meta)
    return [page for page, (_, _, rule) in PAGES.items() if any(re.search(rule, w) for w in ws)]
