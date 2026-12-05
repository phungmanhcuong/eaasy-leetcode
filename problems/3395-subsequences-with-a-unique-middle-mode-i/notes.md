## The task

Count the subsequences of length 5 whose middle number (the third one) is the *unique mode*: it appears more often than every other value in
the subsequence. Return the count modulo 10⁹ + 7.

## Background

**Fix the middle index `i`** with value `x`. Pick 2 numbers from the left and 2 from the right. Split by how often `x` appears among the 5:

- **3 or more times:** `x` is always the unique mode (the other values have at most 2). Choose `p` copies of `x` on the left and `q` on the
  right with `p + q ≥ 2`; the rest are non-`x` numbers. Binomial coefficients count this.
- **Exactly twice:** the other 3 numbers must all have different values (else one of them ties with `x`). Say the second `x` is on the left.
  Then we pick 1 non-`x` number on the left and 2 non-`x` numbers on the right, all with different values. Count right pairs with different
  values (all pairs minus equal pairs), times the left choices, minus the cases where the left number's value matches one of the right pair.
- **Once:** never valid (all 5 would appear once, so there is no unique mode).

With value counts kept for the left and right side, each middle index takes one pass over the distinct values.

## Approaches

### 1. Fix the middle index; if its value x appears at least 3 times among the 5, it is always the unique mode; if exactly twice, the other 3 values must all be different; count both cases with the left and right value counts

**Complexity.** O(n · d) for `d` distinct values.

<!-- code: count_by_middle -->

## The general form

*Count subsequences around a fixed middle: split by how many copies of the middle value are chosen, then count each case with prefix and
suffix counts.*

- 3395 Subsequences with a Unique Middle Mode I.
- 1395 Count Number of Teams.

## Edge cases

- All values equal (every subsequence counts).
- All values different (0).

## Related problems

- 1395.
