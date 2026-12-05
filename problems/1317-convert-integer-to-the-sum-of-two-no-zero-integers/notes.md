## The task

Write `n` as `a + b` where neither `a` nor `b` has a 0 digit. Return any such pair.

## Background

**Just try.** Start with `a = 1` and go up; check both numbers for a zero digit. A valid split shows up very
quickly: only a few values of `a` can be "bad", because most numbers have no zero.

**Checking.** Several pairs work: the tests check the sum and that neither number contains 0.

## Approaches

### 1. Try a = 1, 2, ...; return the first split where neither a nor n - a contains a zero

**Complexity.** A few steps in practice; at worst O(n log n).

<!-- code: try_splits -->

## The general form

*When answers are plentiful, a short search finds one.*

- 1317 Convert Integer to the Sum of Two No-Zero Integers.
- 1304 Find N Unique Integers Sum up to Zero.

## Edge cases

- Small `n` (2: `1 + 1`).
- Round numbers like 100 or 10000.

## Related problems

- 1304.
