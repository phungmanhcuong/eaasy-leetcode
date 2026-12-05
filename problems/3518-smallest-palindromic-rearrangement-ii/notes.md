## The task

`s` is a palindrome. Among all *different* palindromes made from its letters, sorted in dictionary order, return the `k`-th one, or an empty string
if there are fewer than `k`.

## Background

**Work on the first half.** Each palindrome comes from exactly one ordering of the half letters (plus the fixed middle letter). So we need the
`k`-th ordering of a multiset of letters.

**Build it letter by letter.** For each position try letters from `a` up. Count the orderings of the letters that remain: a multinomial
coefficient, the product of `C(placed so far, count of this letter)`. If `k` is bigger, skip that whole group; otherwise take the letter.

**Huge counts.** `k` is at most 10⁶, so every count is capped just above `k`. A binomial `C(n, r)` grows while it is built step by step, so the
build can stop as soon as it passes the cap.

## Approaches

### 1. Build the first half letter by letter; for each candidate letter (smallest first), count the different arrangements of the remaining half letters (a multinomial, capped above k); skip whole groups while k is larger, then mirror the half

**Complexity.** O(n · 26 · 26) count checks.

<!-- code: kth_half -->

## The general form

*The `k`-th arrangement of a multiset: count arrangements with multinomials (capped) and skip whole groups.*

- 3518 Smallest Palindromic Rearrangement II.
- 60 Permutation Sequence.

## Edge cases

- Fewer than `k` palindromes (empty string).
- All letters equal.

## Related problems

- 3517, 60.
