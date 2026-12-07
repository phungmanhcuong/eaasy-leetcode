# Problem families

There are thousands of problems but only a few kinds of question. This page groups the 33
[techniques](../patterns/README.md) into 11 families by the question they answer. It then gives two lookup tables:

- **Signals**: words in a problem statement, and the technique they point to.
- **Disguises**: problems that look different but are the same problem in another form.

Use it to match a new problem to one you have already solved. [How to solve a problem](approach.md) is the
step-by-step method; this page is step 1 and step 4 of it, done by lookup.

## How to match a new problem

1. **Strip the story.** Write the input as plain things: numbers, a grid, a graph, intervals, strings.
2. **Name the question.** Find it in the [families table](#the-11-families) below.
3. **Check the signals.** Look for the statement's key words in the [signal table](#signals-in-the-statement).
4. **Check for a disguise.** If the input is a grid, a string, intervals or a tree, see the
   [disguise table](#the-same-problem-in-another-form). The problem may be a known one in another form.
5. **Check the limits.** They must allow the technique's running time (see
   [step 2 of the method](approach.md#2-read-the-limits-and-pick-the-time-you-can-afford)).
6. **Read the closest solved problem.** Its page ends with *The general form*: the whole family, and what changes
   from one member to the next.

## The 11 families

| Family | The question it answers | Techniques | Start with |
|---|---|---|---|
| **Look up** | "Have I seen this before? Where?" | [hashing](../patterns/hashing.md), [trie](../patterns/trie.md), [sorting](../patterns/sorting.md) | [1. Two Sum](../problems/0001-two-sum/README.md), [49. Group Anagrams](../problems/0049-group-anagrams/README.md), [208. Implement Trie (Prefix Tree)](../problems/0208-implement-trie-prefix-tree/README.md) |
| **Pair up** | "Which two items fit together?" | [two pointers](../patterns/two-pointers.md), [sorting](../patterns/sorting.md), [hashing](../patterns/hashing.md) | [167. Two Sum II - Input Array Is Sorted](../problems/0167-two-sum-ii-input-array-is-sorted/README.md), [15. 3Sum](../problems/0015-3sum/README.md), [11. Container With Most Water](../problems/0011-container-with-most-water/README.md) |
| **Contiguous stretch** | "Which subarray or substring is best, or how many qualify?" | [sliding window](../patterns/sliding-window.md), [prefix sums](../patterns/prefix-sums.md), [monotonic queue](../patterns/monotonic-stack.md) | [3. Longest Substring Without Repeating Characters](../problems/0003-longest-substring-without-repeating-characters/README.md), [560. Subarray Sum Equals K](../problems/0560-subarray-sum-equals-k/README.md), [239. Sliding Window Maximum](../problems/0239-sliding-window-maximum/README.md) |
| **Search the answer** | "What is the smallest x that works?" | [binary search](../patterns/binary-search.md) | [704. Binary Search](../problems/0704-binary-search/README.md), [875. Koko Eating Bananas](../problems/0875-koko-eating-bananas/README.md), [410. Split Array Largest Sum](../problems/0410-split-array-largest-sum/README.md) |
| **Process in the right order** | "What comes next: the nearest bigger, the smallest, the most recent?" | [stack](../patterns/stack.md), [monotonic stack](../patterns/monotonic-stack.md), [heap](../patterns/heap.md) | [20. Valid Parentheses](../problems/0020-valid-parentheses/README.md), [739. Daily Temperatures](../problems/0739-daily-temperatures/README.md), [215. Kth Largest Element in an Array](../problems/0215-kth-largest-element-in-an-array/README.md) |
| **Reach and connect** | "Can I get from A to B? How cheaply? What is connected?" | [BFS](../patterns/bfs.md), [DFS](../patterns/backtracking.md), [union-find](../patterns/union-find.md), [shortest paths](../patterns/shortest-paths.md), [topological sort](../patterns/topological-sort.md), [graph structure](../patterns/graphs.md) | [200. Number of Islands](../problems/0200-number-of-islands/README.md), [743. Network Delay Time](../problems/0743-network-delay-time/README.md), [207. Course Schedule](../problems/0207-course-schedule/README.md) |
| **Recursive structure** | "What is the answer for a node, given its children's answers?" | [trees](../patterns/trees.md), [linked lists](../patterns/linked-lists.md) | [104. Maximum Depth of Binary Tree](../problems/0104-maximum-depth-of-binary-tree/README.md), [236. Lowest Common Ancestor of a Binary Tree](../problems/0236-lowest-common-ancestor-of-a-binary-tree/README.md), [206. Reverse Linked List](../problems/0206-reverse-linked-list/README.md) |
| **Best series of choices** | "What is the best (or number of) ways to make a series of decisions?" | [dynamic programming](../patterns/dynamic-programming.md), [greedy](../patterns/greedy.md), [backtracking](../patterns/backtracking.md), [try everything](../patterns/brute-force.md) | [70. Climbing Stairs](../problems/0070-climbing-stairs/README.md), [322. Coin Change](../problems/0322-coin-change/README.md), [435. Non-overlapping Intervals](../problems/0435-non-overlapping-intervals/README.md), [46. Permutations](../problems/0046-permutations/README.md) |
| **Many range questions** | "Many questions about ranges, maybe with updates in between" | [prefix sums](../patterns/prefix-sums.md), [range-query trees](../patterns/range-query-trees.md), [intervals and sweep line](../patterns/intervals.md) | [303. Range Sum Query - Immutable](../problems/0303-range-sum-query-immutable/README.md), [307. Range Sum Query - Mutable](../problems/0307-range-sum-query-mutable/README.md), [56. Merge Intervals](../problems/0056-merge-intervals/README.md) |
| **Use the numbers' structure** | "Is there a formula, or a trick with bits, digits or primes?" | [bit manipulation](../patterns/bit-manipulation.md), [number theory](../patterns/number-theory.md), [digits](../patterns/digits.md), [geometry](../patterns/geometry.md) | [136. Single Number](../problems/0136-single-number/README.md), [204. Count Primes](../problems/0204-count-primes/README.md), [50. Pow(x, n)](../problems/0050-powx-n/README.md) |
| **Follow the rules** | "Do exactly what the statement says, but fast enough" | [simulation](../patterns/simulation.md), [design](../patterns/design.md), [string processing](../patterns/string-processing.md), [string algorithms](../patterns/strings.md), [grids](../patterns/matrices.md), [one pass](../patterns/one-pass.md) | [146. LRU Cache](../problems/0146-lru-cache/README.md), [54. Spiral Matrix](../problems/0054-spiral-matrix/README.md), [8. String to Integer (atoi)](../problems/0008-string-to-integer-atoi/README.md) |

Families overlap on purpose. [322. Coin Change](../problems/0322-coin-change/README.md) is in "best series of choices" (DP), but its BFS solution treats each amount
as a node, which puts it in "reach and connect" too. When one family gets stuck, try the other view.

## Signals in the statement

| The statement says ... | Think of | Example |
|---|---|---|
| "two numbers that add up to", "pair with difference k" | hash map; two pointers if sorted | [1. Two Sum](../problems/0001-two-sum/README.md), [167. Two Sum II - Input Array Is Sorted](../problems/0167-two-sum-ii-input-array-is-sorted/README.md) |
| "longest / shortest substring (subarray) such that ..." | sliding window | [3. Longest Substring Without Repeating Characters](../problems/0003-longest-substring-without-repeating-characters/README.md), [209. Minimum Size Subarray Sum](../problems/0209-minimum-size-subarray-sum/README.md) |
| "number of subarrays with sum (or XOR) equal to k" | prefix sums + hash map | [560. Subarray Sum Equals K](../problems/0560-subarray-sum-equals-k/README.md), [974. Subarray Sums Divisible by K](../problems/0974-subarray-sums-divisible-by-k/README.md) |
| "minimum possible maximum", "maximum possible minimum", "smallest speed / capacity" | binary search on the answer | [875. Koko Eating Bananas](../problems/0875-koko-eating-bananas/README.md), [1011. Capacity To Ship Packages Within D Days](../problems/1011-capacity-to-ship-packages-within-d-days/README.md) |
| "sorted array", "find the position of", "rotated" | binary search | [33. Search in Rotated Sorted Array](../problems/0033-search-in-rotated-sorted-array/README.md), [34. Find First and Last Position of Element in Sorted Array](../problems/0034-find-first-and-last-position-of-element-in-sorted-array/README.md) |
| "next greater / smaller element", "how many days until" | monotonic stack | [739. Daily Temperatures](../problems/0739-daily-temperatures/README.md), [496. Next Greater Element I](../problems/0496-next-greater-element-i/README.md) |
| "k-th largest", "top k", "k closest", "merge k sorted" | heap | [215. Kth Largest Element in an Array](../problems/0215-kth-largest-element-in-an-array/README.md), [23. Merge k Sorted Lists](../problems/0023-merge-k-sorted-lists/README.md) |
| "valid parentheses", "evaluate the expression", "undo" | stack | [20. Valid Parentheses](../problems/0020-valid-parentheses/README.md), [150. Evaluate Reverse Polish Notation](../problems/0150-evaluate-reverse-polish-notation/README.md) |
| "shortest path", "minimum steps", grid with obstacles, all moves cost 1 | BFS | [1091. Shortest Path in Binary Matrix](../problems/1091-shortest-path-in-binary-matrix/README.md), [127. Word Ladder](../problems/0127-word-ladder/README.md) |
| "cheapest", "minimum time", edges with weights | Dijkstra | [743. Network Delay Time](../problems/0743-network-delay-time/README.md), [1514. Path with Maximum Probability](../problems/1514-path-with-maximum-probability/README.md) |
| "prerequisites", "dependencies", "order of tasks" | topological sort | [207. Course Schedule](../problems/0207-course-schedule/README.md), [210. Course Schedule II](../problems/0210-course-schedule-ii/README.md) |
| "connected", "groups", "friends of friends", edges added one by one | union-find or DFS | [547. Number of Provinces](../problems/0547-number-of-provinces/README.md), [684. Redundant Connection](../problems/0684-redundant-connection/README.md) |
| "number of ways", "modulo 10⁹ + 7" | dynamic programming (often with counting) | [70. Climbing Stairs](../problems/0070-climbing-stairs/README.md), [62. Unique Paths](../problems/0062-unique-paths/README.md) |
| "minimum cost / maximum profit" with choices at every step | dynamic programming | [322. Coin Change](../problems/0322-coin-change/README.md), [198. House Robber](../problems/0198-house-robber/README.md) |
| "maximum number of non-overlapping", "minimum number of rooms / arrows" | greedy on sorted intervals | [435. Non-overlapping Intervals](../problems/0435-non-overlapping-intervals/README.md), [452. Minimum Number of Arrows to Burst Balloons](../problems/0452-minimum-number-of-arrows-to-burst-balloons/README.md) |
| "all permutations / subsets / combinations", n ≤ 20 | backtracking or bitmasks | [46. Permutations](../problems/0046-permutations/README.md), [78. Subsets](../problems/0078-subsets/README.md) |
| "range sum with updates", "count smaller after self" | Fenwick or segment tree | [307. Range Sum Query - Mutable](../problems/0307-range-sum-query-mutable/README.md), [315. Count of Smaller Numbers After Self](../problems/0315-count-of-smaller-numbers-after-self/README.md) |
| "prefix of words", "autocomplete", "maximum XOR of two numbers" | trie | [208. Implement Trie (Prefix Tree)](../problems/0208-implement-trie-prefix-tree/README.md), [421. Maximum XOR of Two Numbers in an Array](../problems/0421-maximum-xor-of-two-numbers-in-an-array/README.md) |
| "appears once while others appear twice", "power of two" | bit manipulation | [136. Single Number](../problems/0136-single-number/README.md), [231. Power of Two](../problems/0231-power-of-two/README.md) |
| "design a class with get / put in O(1)" | hash map + linked list (or the right pair of structures) | [146. LRU Cache](../problems/0146-lru-cache/README.md), [380. Insert Delete GetRandom O(1)](../problems/0380-insert-delete-getrandom-o1/README.md) |
| "palindrome", "find a pattern in a long text" | string algorithms (two ends, KMP, rolling hash) | [5. Longest Palindromic Substring](../problems/0005-longest-palindromic-substring/README.md), [28. Find the Index of the First Occurrence in a String](../problems/0028-find-the-index-of-the-first-occurrence-in-a-string/README.md) |

## The same problem in another form

Many problems are a known problem in another form. Once you see the real form, you can reuse a solved problem's
code.

| Looks like | Is really | Same idea, two problems |
|---|---|---|
| a grid of land and water | a graph: cells are nodes, neighbouring cells are edges | [200. Number of Islands](../problems/0200-number-of-islands/README.md) ↔ [547. Number of Provinces](../problems/0547-number-of-provinces/README.md) (count the connected groups) |
| words that differ by one letter | BFS on a graph you never build in full | [127. Word Ladder](../problems/0127-word-ladder/README.md) ↔ [752. Open the Lock](../problems/0752-open-the-lock/README.md) |
| several cells spreading at the same time | BFS that starts from every source at once | [994. Rotting Oranges](../problems/0994-rotting-oranges/README.md) ↔ [542. 01 Matrix](../problems/0542-01-matrix/README.md) |
| courses with prerequisites | topological sort of a directed graph | [207. Course Schedule](../problems/0207-course-schedule/README.md) ↔ [2115. Find All Possible Recipes from Given Supplies](../problems/2115-find-all-possible-recipes-from-given-supplies/README.md) |
| a list of meetings or intervals | events on a number line, sorted by time | [56. Merge Intervals](../problems/0056-merge-intervals/README.md) ↔ [1094. Car Pooling](../problems/1094-car-pooling/README.md) |
| a substring with a rule | a sliding window, the same as on a list of numbers | [76. Minimum Window Substring](../problems/0076-minimum-window-substring/README.md) ↔ [209. Minimum Size Subarray Sum](../problems/0209-minimum-size-subarray-sum/README.md) |
| counting subarrays with a sum, a remainder, or an odd count | prefix values stored in a hash map | [560. Subarray Sum Equals K](../problems/0560-subarray-sum-equals-k/README.md) ↔ [1248. Count Number of Nice Subarrays](../problems/1248-count-number-of-nice-subarrays/README.md) |
| "minimize the largest part" | binary search on the answer, with a greedy check | [410. Split Array Largest Sum](../problems/0410-split-array-largest-sum/README.md) ↔ [1011. Capacity To Ship Packages Within D Days](../problems/1011-capacity-to-ship-packages-within-d-days/README.md) |
| an array of numbers from 1 to n with one repeat | a linked list with a cycle (index → value) | [141. Linked List Cycle](../problems/0141-linked-list-cycle/README.md) ↔ [287. Find the Duplicate Number](../problems/0287-find-the-duplicate-number/README.md) |
| a list of stock prices | the best subarray of day-to-day changes | [121. Best Time to Buy and Sell Stock](../problems/0121-best-time-to-buy-and-sell-stock/README.md) ↔ [53. Maximum Subarray](../problems/0053-maximum-subarray/README.md) |
| a tree given as a list of edges | a graph with no cycles: BFS from the leaves inwards | [104. Maximum Depth of Binary Tree](../problems/0104-maximum-depth-of-binary-tree/README.md) ↔ [310. Minimum Height Trees](../problems/0310-minimum-height-trees/README.md) |
| choosing a subset of up to 20 items | the bits of a number from 0 to 2ⁿ − 1 | [78. Subsets](../problems/0078-subsets/README.md) ↔ [1986. Minimum Number of Work Sessions to Finish the Tasks](../problems/1986-minimum-number-of-work-sessions-to-finish-the-tasks/README.md) |
| deleting letters to make two strings equal | the longest common subsequence | [1143. Longest Common Subsequence](../problems/1143-longest-common-subsequence/README.md) ↔ [583. Delete Operation for Two Strings](../problems/0583-delete-operation-for-two-strings/README.md) |
| nested brackets | a depth counter or a stack | [20. Valid Parentheses](../problems/0020-valid-parentheses/README.md) ↔ [1249. Minimum Remove to Make Valid Parentheses](../problems/1249-minimum-remove-to-make-valid-parentheses/README.md) |

### Forms from real software

The same techniques solve everyday engineering tasks. Seeing the problem behind a real task works both ways.

| Real task | Technique | Problem |
|---|---|---|
| rate limiter: requests in the last N seconds | sliding window over timestamps | [933. Number of Recent Calls](../problems/0933-number-of-recent-calls/README.md) |
| build order of packages or jobs | topological sort | [210. Course Schedule II](../problems/0210-course-schedule-ii/README.md) |
| merging accounts or networks that share a member | union-find | [721. Accounts Merge](../problems/0721-accounts-merge/README.md) |
| task scheduler with cooldowns | heap of the most frequent tasks, or counting | [621. Task Scheduler](../problems/0621-task-scheduler/README.md) |
| search box suggestions | trie, or sorting + binary search | [1268. Search Suggestions System](../problems/1268-search-suggestions-system/README.md) |
| cache that drops the least recently used item | hash map + doubly linked list | [146. LRU Cache](../problems/0146-lru-cache/README.md) |
| booking calendar without double booking | sorted intervals or sweep line | [729. My Calendar I](../problems/0729-my-calendar-i/README.md) |
| text diff | longest common subsequence, edit distance | [72. Edit Distance](../problems/0072-edit-distance/README.md) |
