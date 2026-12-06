# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [Unreleased]

### Added
- The structure: one folder per problem with solution files in Java and Python exactly as LeetCode takes them, shared
  cases in `cases.json`, and an explanation in `notes.md` (background, each approach, the general form).
- Runners for both languages with no dependencies (`tools/run.py`), a page generator with a staleness and link check
  (`tools/gen_docs.py`), and GitHub Actions.
- Problems 1 to 200: all 176 free algorithm problems in that range, each in Java and Python with several
  approaches and an explanation (754 solution files, 4,051 cases).
- Problems 201 to 400: all 137 free algorithm problems in that range (530 solution files, 3,007 cases). Iterator,
  codec, hidden-API and randomised designs run through adapters; random results are checked for uniformity with a
  tolerance of 7 % over 10,000 expected draws per outcome.
- Problems 401 to 600: all 148 free algorithm problems in that range (N-ary and quad trees, a multilevel list,
  codecs and eight randomised designs through adapters).
- Problems 601 to 800: all 150 free algorithm problems in that range (570 solution files, 1,466 cases):
  interval and calendar designs, tries, shortest paths, parsers (Lisp expressions, polynomials, chemical
  formulas), and constructive problems checked by property instead of by one expected output.
- Problems 801 to 1000: all 200 free algorithm problems in that range (650 solution files, 1,736 cases):
  games with cycles solved by retrograde analysis, subset DP over orderings, interval DP, digit DP, random
  sampling checked statistically, and geometry kept in integer arithmetic.
- Problems 1001 to 1200: all 118 free algorithm problems in that range (304 solution files, 1,042 cases):
  bridges by low-link DFS, a segment tree of majority candidates, rolling-hash search, recursive-descent
  parsers, and bounded search on a grid too large to store.
- Problems 4001 to 4128: all 111 free algorithm problems in that range (222 solution files, 466 cases):
  event heaps for signal timing, per-bit nearest positions for AND-equals-minimum counts,
  sums over subsets for hitting every window, and two Fenwick trees for weighted range sums.
- Problems 3801 to 4000: all 170 free algorithm problems in that range (340 solution files, 664 cases):
  a penalty search ("Aliens trick") for at most m subarrays, Manacher for palindromic sums,
  Mobius counting for co-prime values, and 2D sparse tables for rectangle maximums.
- Problems 3601 to 3800: all 163 free algorithm problems in that range (326 solution files, 495 cases):
  linear recurrences found with Berlekamp-Massey, persistent segment trees for range medians,
  rerooting on trees, and stock-style DPs for split scores.
- Problems 3401 to 3600: all 160 free algorithm problems in that range (320 solution files, 519 cases):
  small-to-large on trees, segment trees that count prefixes, binary lifting to find a path's median,
  and bitset DP for exact path weights.
- Problems 3201 to 3400: all 155 free algorithm problems in that range (310 solution files, 419 cases):
  sweeps with a Fenwick tree for empty rectangles, tree DP that keeps the best child gains, Dijkstra over
  numbers, and counting subsequences around a fixed middle.
- Problems 3001 to 3200: all 148 free algorithm problems in that range (296 solution files, 405 cases):
  answering queries backwards, segment trees that store a small state for each end of a range, bitsets for
  "which totals can be reached", and counting by number of jumps.
- Problems 2801 to 3000: all 138 free algorithm problems in that range (276 solution files, 414 cases):
  counting with digits and with inclusion-exclusion, jump tables for repeated moves, segment trees that add to a range,
  and palindrome checks by letter counts.
- Problems 2601 to 2800: all 110 free algorithm problems in that range (220 solution files, 315 cases):
  counting numbers by their digits, Dijkstra run twice to choose edge weights, letter-parity masks on tree paths,
  and a knapsack that covers walls.
- Problems 2401 to 2600: all 172 free algorithm problems in that range (344 solution files, 486 cases):
  segment trees with lazy flips, rerooting, Dijkstra with waiting, and a four-heap bridge simulation.
- Problems 2201 to 2400: all 155 free algorithm problems in that range (310 solution files, 433 cases):
  segment trees for runs and seat booking, the Z-function, divisor chains by prime exponents, and k-th subset sums with a heap.
- Problems 2001 to 2200: all 156 free algorithm problems in that range (312 solution files, 497 cases):
  Eulerian paths, meet in the middle with fixed sizes, Fenwick-tree triplet counts, and digits of huge products.
- Problems 1801 to 2000: all 151 free algorithm problems in that range (302 solution files, 495 cases):
  Manacher's algorithm, rolling hashes with binary search, a trie with removal during a DFS, and prime-mask DPs.
- Problems 1601 to 1800: all 150 free algorithm problems in that range (300 solution files, 604 cases):
  a game solved backwards from its endings, meet in the middle, a broken-profile grid DP, and offline queries with a bit trie.
- Problems 1401 to 1600: all 153 free algorithm problems in that range (308 solution files, 752 cases):
  binary lifting, a Fenwick tree for shifting positions, nested ternary search, and bitmask DPs over people and courses.
- Problems 1201 to 1400: all 148 free algorithm problems in that range (322 solution files, 987 cases):
  a skip list, a cryptarithm solver, digit DP with a forbidden word, 0-1 BFS, and bitmask DP over seating rows.
- Adapters for problems whose input is not a plain value (cycles, shared tails, random pointers, graphs, `next`
  pointers); see `docs/cases-format.md`.
- `tools/review_packet.py`: builds a review prompt for a set of problems, optionally with planted errors to
  measure a reviewer's catch rate.

### Removed
- The empty Maven skeleton (`pom.xml`, `Main.java`).
