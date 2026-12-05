## The task

The *punishment number* of `n` is the sum of `i²` over all `i` from 1 to `n` such that the digits of `i²` can be cut into
pieces whose values add up to `i`. (For 36: 1296 → 1 + 29 + 6 = 36.)

## Background

**Try every cut.** `i²` has at most 7 digits, so there are at most 2⁶ = 64 ways to cut it. Try them with backtracking:
take a first piece, then cut the rest. Stop a branch early once a piece is already bigger than what is left to reach.

## Approaches

### 1. For each i, try every way to cut the digits of i * i into pieces and see if the pieces can add up to i; if yes, add i * i

**Complexity.** O(n · 2ᵈ) for `d` digits.

<!-- code: split_square -->

## The general form

*Cut a digit string into numbers with a target sum: backtracking over the first piece.*

- 2698 Find the Punishment Number of an Integer.
- 282 Expression Add Operators.

## Edge cases

- `n = 1` (1).

## Related problems

- 282.
