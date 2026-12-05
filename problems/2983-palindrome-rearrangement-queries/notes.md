## The task

`s` has even length. Each query `[a, b, c, d]` lets you rearrange the letters of `s[a..b]` (in the first half) and of `s[c..d]` (in
the second half). Can `s` then be a palindrome? Queries are independent.

## Background

**Flip the second half.** A palindrome means letter `i` equals letter `n − 1 − i`. Write the first half as `A` and the second half
backwards as `B`. Then we need `A = B`, position by position. The query's second range becomes a range of `B`.

**Outside both ranges, nothing moves.** Every position there must already match. A prefix count of mismatches checks that fast.

**Inside, compare letter counts** (prefix counts per letter). Three cases:

- **The ranges are apart.** Each range must hold the same letters as the fixed part it faces, and the gap between them must already
  match.
- **One range covers the other.** That side can be arranged freely over the whole area, so both sides just need the same letters there.
- **They partly overlap**, like `A` free on `[a, b]` and `B` free on `[c, d]` with `a < c ≤ b < d`:
  - `A`'s range must first cover `B`'s fixed letters on `[a, c − 1]`;
  - `B`'s range must first cover `A`'s fixed letters on `[b + 1, d]`;
  - the letters each side has left over go into the shared part, so they must be the same.

## Approaches

### 1. Flip the second half so position i of each half must match; outside the two free ranges every letter must already match; inside, compare letter counts with prefix sums, handling the cases where the ranges are apart, one inside the other, or partly overlapping

**Complexity.** O(26 (n + q)).

<!-- code: mirror_counts -->

## The general form

*Palindrome with free ranges: mirror one half, then compare letter counts range by range.*

- 2983 Palindrome Rearrangement Queries.
- 1177 Can Make Palindrome from Substring.

## Edge cases

- One range covers the whole half.
- A mismatch outside both ranges (false).

## Related problems

- 1177.
