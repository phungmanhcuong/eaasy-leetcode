## The task

Return the sum of the XOR of every subset (the empty subset counts as 0).

## Background

**Trying all subsets works** (at most 2¹² of them).

**Faster: look at one bit.** If some number has bit `b`, then exactly half of all subsets have an odd number of
numbers with that bit (pair each subset with the one that adds or removes that number). So bit `b` contributes
`2^b · 2^(n−1)`. Adding over all bits that appear anywhere gives `(OR of all numbers) · 2^(n−1)`.

## Approaches

### 1. A bit that appears in some number is set in exactly half of all subset XORs, so the total is (OR of all numbers) * 2^(n - 1)

**Complexity.** O(n).

<!-- code: or_times_half -->

## The general form

*Sums over all subsets: count how many subsets have each bit (often exactly half).*

- 1863 Sum of All Subset XOR Totals.
- 78 Subsets.

## Edge cases

- One number.

## Related problems

- 78.
