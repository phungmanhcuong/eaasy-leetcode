## The task

Is there a number `x ≥ 0` such that `x` plus its digit-reversed copy equals `num`?

## Background

**`num` is at most 10⁵,** so just try every `x` from 0 to `num`.

## Approaches

### 1. Try every x from 0 to num and check whether x plus its reverse equals num

**Complexity.** O(num log num).

<!-- code: try_each_x -->

## The general form

*Small search space: try every candidate.*

- 2443 Sum of Number and Its Reverse.
- 2442 Count Number of Distinct Integers After Reverse Operations.

## Edge cases

- `num = 0` (x = 0 works).

## Related problems

- 2442.
