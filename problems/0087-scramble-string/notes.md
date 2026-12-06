## The task

A string is *scrambled* by this recursive procedure: if it has more than one letter, split it at any point into
two non-empty parts, optionally swap the two parts, and scramble each part in the same way. Given two strings of
equal length, decide whether the second can be obtained from the first.

## Background

**The definition is a recursion; the solution is the same recursion with a memo.** `b` is a scramble of `a` when
`a == b`, or there is a split point `k` such that

```text
not swapped:  b[0..k)   is a scramble of a[0..k)   and  b[k..n)   of a[k..n)
swapped:      b[n-k..n) is a scramble of a[0..k)   and  b[0..n-k) of a[k..n)
```

In the swapped case the first `k` letters of `a` end up at the **end** of `b`; getting those indices right is
most of the work.

**Sub-problems are pairs of substrings of equal length**, described by three numbers: the start in `a`, the start
in `b`, and the length. That gives O(n³) states, and each tries O(n) split points: O(n⁴). With n ≤ 30 this is
about 800 000 basic steps. Without the memo the same pairs are recomputed exponentially often.

**This is interval DP with a split point**, the shape "solve a range by trying every place to cut it":
matrix-chain multiplication, 312 Burst Balloons, 1000 Minimum Cost to Merge Stones, 241 Different Ways to Add
Parentheses. Here the "range" is a pair of ranges.

**A necessary condition as pruning.** Scrambling only moves letters, so the two pieces must contain the same
letters. Checking the letter counts first rejects most hopeless pairs at once; it is not required for
correctness, only for speed.

## Approaches

### 1. Recursion over (start in s1, start in s2, length) with memo

**Complexity.** There are O(n³) states, each trying O(n) splits. This version uses the substrings themselves as memo keys, so every split also copies and hashes O(n) letters: O(n⁵) time, and the memo holds O(n³) strings of up to n letters: O(n⁴) space. Keying on (i, j, length) instead gives O(n⁴) time and O(n³) space, like approach 2.

**Choose it when** asked this question: it mirrors the definition and evaluates only reachable states.

> [!NOTE]
> The Python version memoises on the substrings themselves, which is shorter; the Java version uses indices to
> avoid creating substrings. Both describe the same states.

<!-- code: memo_recursion -->

### 2. Bottom-up table by length

Fill `ok[len][i][j]` for growing `len`; pairs of length 1 are a letter comparison.

**Complexity.** O(n⁴) time, O(n³) space; it evaluates all states, reachable or not.

**Choose it when** recursion is unwanted, or to see the "by increasing length" order that every interval DP uses.

<!-- code: dp_table -->

## The general form

*Decide or optimise over all ways to cut a range in two and combine the halves:*

```text
solve(range) = combine over all split points k of  solve(left part), solve(right part)
```

| Problem | Range | Combine |
|---|---|---|
| 87 Scramble String | a pair of equal-length substrings | or of (and, and) for two arrangements |
| 241 Different Ways to Add Parentheses | an expression | all values of left ⊕ right |
| 312 Burst Balloons | an interval of balloons | max with the last balloon burst |
| 1039 Minimum Score Triangulation | a polygon chain | min over the apex |
| 96 / 95 Unique Binary Search Trees | a range of keys | product / pairs over the root |

## Edge cases

- Equal strings; single letters.
- The same letters in an arrangement that no sequence of splits can reach (`abcd` → `bdac`).
- Different letter multisets.
- Repeated letters (several split points work).

## Related problems

- 312 Burst Balloons, 241 Different Ways to Add Parentheses, 96 Unique Binary Search Trees, 97 Interleaving
  String.
