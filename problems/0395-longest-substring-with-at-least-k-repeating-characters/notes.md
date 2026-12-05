## The task

Return the length of the longest substring in which **every letter that appears, appears at least `k` times**.

## Background

**Why the usual sliding window fails.** A sliding window needs a monotone condition: if a window is bad,
growing it stays bad (or shrinking it stays good). Here neither holds: `"aab"` is bad for k = 2, and extending
it to `"aabb"` makes it good. There is no rule telling the left edge when to move.

Two ways to restore structure:

**1. Divide and conquer on "impossible" letters.** Count the letters of the whole string. A letter that occurs
fewer than `k` times **in total** can never be inside a valid substring (a substring contains at most all of its
copies). So such letters are walls: the answer lies entirely within one of the pieces between them. Recurse on
each piece, with fresh counts (a letter frequent overall may be rare inside a piece). If no letter is rare, the
whole string is valid.

Each level of recursion eliminates at least one letter of the alphabet from every piece, so the depth is at most
26 and each level does O(n) work: O(26·n).

**2. Add a parameter that makes the window monotone.** Fix the number of **distinct letters** the window must
contain, `target` = 1, 2, …, 26. For a fixed target the condition "at most `target` distinct letters" *is*
monotone: grow on the right, shrink from the left while there are too many kinds. During the scan track how many
of the letters in the window have reached count `k`; when all `target` kinds have, the window is valid. The
best over all 26 targets is the answer: 26 linear passes.

The second technique, **enumerate an auxiliary quantity so that the remaining condition becomes
window-friendly**, is worth remembering: it also solves 992 (exactly K distinct, as "at most K" minus "at most
K − 1") and 2953.

## Approaches

### 1. Split at the letters that occur fewer than k times and recurse on the pieces

**Complexity.** O(26·n) time; recursion depth at most 26.

**Choose it when** asked this question; the argument is short.

<!-- code: divide_and_conquer -->

### 2. For each target number of distinct letters, a sliding window

**Complexity.** O(26·n) time, O(1) space.

**Choose it when** you want an iterative solution, or to demonstrate the "add a parameter" trick.

<!-- code: window_per_distinct_count -->

## The general form

*Longest substring under a frequency condition:*

| Problem | Condition | Tool |
|---|---|---|
| 3 Longest Substring Without Repeating Characters | every count ≤ 1 | plain sliding window (monotone) |
| 340 / 159 At Most K Distinct Characters | distinct ≤ k | plain sliding window |
| 424 Longest Repeating Character Replacement | length − max count ≤ k | sliding window |
| 395 At Least K Repeating Characters | every count ≥ k | not monotone: split on rare letters, or a window per distinct count |
| 992 Subarrays with K Different Integers | distinct = k | atMost(k) − atMost(k − 1) |
| 2953 Count Complete Substrings | every count = k | window per number of distinct letters |

## Edge cases

- `k = 1` (the whole string).
- `k` larger than the string (0).
- A piece that looks valid by the outer counts and is not after the split.
- The whole string valid.

## Related problems

- 3 Longest Substring Without Repeating Characters, 340, 992 Subarrays with K Different Integers, 2953.
