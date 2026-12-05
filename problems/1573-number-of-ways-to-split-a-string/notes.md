## The task

Cut a binary string into three non-empty parts with the **same number of 1s** in each. Count the ways,
modulo 10⁹ + 7.

## Background

**Each part needs exactly a third of the ones.** If the total is not divisible by 3, the answer is 0.

**Where can the first cut go?** After the last 1 of the first third and before the first 1 of the second
third. If those two ones are at positions `a` and `b`, there are `b − a` places for the cut. The same goes
for the second cut. The two choices are independent, so multiply.

**No ones at all.** Then any two cuts work, as long as each part is non-empty: choose 2 of the `n − 1` gaps,
`(n − 1)(n − 2) / 2`.

## Approaches

### 1. Each part needs a third of the ones; a cut can go anywhere in the run of zeros after the last one of the first (and second) third; multiply the choices

**Complexity.** O(n).

<!-- code: gaps_after_thirds -->

## The general form

*Split into parts with equal counts: the cut points must fall in the gaps between fixed items; multiply the
gap sizes.*

- 1573 Number of Ways to Split a String.
- 1013 Partition Array Into Three Parts With Equal Sum.

## Edge cases

- No ones (choose any two gaps).
- A count of ones not divisible by 3 (0).

## Related problems

- 1013.
