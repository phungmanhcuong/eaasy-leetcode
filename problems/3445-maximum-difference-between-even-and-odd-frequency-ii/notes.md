## The task

The string uses the digits 0 to 4. Among substrings with at least `k` characters, pick a digit `a` that appears an odd number of times and a digit
`b` that appears an even (non-zero) number of times. Return the largest `count(a) − count(b)`.

## Background

**Fix the pair `(a, b)`.** There are only 20 ordered pairs.

**Prefix counts.** For a substring `(l, r]`, `count(a) = ca[r] − ca[l]` and the same for `b`. The value to maximise is
`(ca[r] − cb[r]) − (ca[l] − cb[l])`, so for each end `r` we want the smallest `ca[l] − cb[l]` among allowed starts.

**Which starts are allowed?**

- Length: `l ≤ r − k`.
- `b` must appear: `cb[l] < cb[r]`.
- Parity: `count(a)` odd means `ca[l]` has the other parity than `ca[r]`; `count(b)` even means `cb[l]` has the same parity as `cb[r]`.

The first two rules only let in more starts as `r` grows, so a pointer adds them once each. Keep the smallest value for each of the 4 parity
pairs.

## Approaches

### 1. Try every pair of digits (a, b); for a substring (l, r], count(a) must be odd and count(b) even and non-zero; walk r, add start positions l once they are at least k back and have fewer b's than r, and keep the smallest (count a - count b) at l for each parity pair

**Complexity.** O(20 · n).

<!-- code: pair_and_parity -->

## The general form

*Substrings with parity rules on counts: prefix counts plus the best value stored per parity state.*

- 3445 Maximum Difference Between Even and Odd Frequency II.
- 1371 Find the Longest Substring Containing Vowels in Even Counts.

## Edge cases

- The answer is negative.

## Related problems

- 3442, 1371.
