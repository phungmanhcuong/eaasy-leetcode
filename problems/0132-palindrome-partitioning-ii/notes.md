## The task

Cut a string into pieces that are all palindromes, using as few cuts as possible. Return that number of cuts.

## Background

Problem 131 listed all palindrome partitions: exponentially many. Asking only for the **best** one collapses the
search into a dynamic program, because the only thing that matters about a prefix is *how few cuts it needs*,
not how it was cut.

**DP over prefixes, by the last piece.** Let `cuts[j]` be the fewest cuts for the prefix ending at `j`. The last
piece is some palindrome `s[i..j]`; before it comes a prefix that must itself be cut optimally:

```text
cuts[j] = 0                               if s[0..j] is a palindrome
cuts[j] = min over i ≥ 1 with s[i..j] a palindrome of  cuts[i−1] + 1
```

This "best way to finish at j = best earlier end + one more piece" shape is the optimisation twin of the counting
recurrence in problem 91 (decode ways) and of 139 Word Break.

**Why greedy fails.** Taking the longest palindromic prefix first is not optimal: `"aaabaa"` → `"aaa" | "b" |
"aa"` (2 cuts) while `"a" | "aabaa"` needs 1.

**Two ways to know which pieces are palindromes.**

- The O(n²) boolean table of problems 5 and 131, then the DP: O(n²) time and **O(n²) memory** (n = 2000: four
  million cells).
- **Generate the palindromes instead of testing substrings.** Expanding around each of the `2n − 1` centres
  (problem 5, approach 1) enumerates every palindromic substring `s[lo..hi]` exactly once. Each one is a
  possible last piece for the prefix ending at `hi`: relax `cuts[hi + 1]` with `cuts[lo] + 1`. Only the
  one-dimensional `cuts` array is stored.

For the second form to be correct, `cuts[lo]` must be final when it is used. It is: every palindrome that ends
before position `lo` has its centre left of the current centre and has been processed already.

**The −1 trick.** Defining `cuts[0] = −1` for the empty prefix makes "the whole prefix is a palindrome" the
ordinary case `cuts[0] + 1 = 0`.

## Approaches

### 1. Expand around each centre and relax the cut count at its right end

**Complexity.** O(n²) time in the worst case (all letters equal), O(n) space.

**Choose it when** asked this question: least memory, no table.

<!-- code: expand_centers -->

### 2. Palindrome table, then fewest cuts per prefix

**Complexity.** O(n²) time and space.

**Choose it when** you come from problem 131 and reuse its table; it is the more literal reading of the
recurrence.

<!-- code: dp_with_table -->

## The general form

*Split a sequence into valid pieces at minimum cost:* `best[j] = min over valid last pieces [i..j] of
best[i−1] + cost(i, j)`.

| Problem | Valid piece | Cost |
|---|---|---|
| 132 Palindrome Partitioning II | a palindrome | 1 per piece (cuts = pieces − 1) |
| 139 Word Break | a dictionary word | feasibility only |
| 1043 Partition Array for Maximum Sum | length ≤ k | max × length (maximise) |
| 1105 Filling Bookcase Shelves | fits the shelf width | height of the tallest book |
| 410 Split Array Largest Sum | any, exactly k pieces | minimise the largest sum |
| 2707 Extra Characters in a String | a dictionary word or a skipped character | skipped characters |

## Edge cases

- Already a palindrome: 0.
- All letters different: `n − 1`.
- All letters equal: 0, and the quadratic worst case for the running time.
- The longest palindromic prefix is not part of the best answer.

## Related problems

- 131 Palindrome Partitioning, 5 Longest Palindromic Substring, 139 Word Break, 1278 Palindrome Partitioning III.
