## The task

One operation picks two positive numbers `x` and `y`, removes them, and adds `x % y` to the array. Return the shortest length you can reach.

## Background

**Watch the smallest value `m`.** Two cases:

- **Some number is not a multiple of `m`.** Then `x % m` is a new value smaller than `m` (and positive). A single smallest value can use
  `small % big = small` to remove every other number one by one. Length 1.
- **Every number is a multiple of `m`.** A bigger number can be removed with `m % big = m`: one `m` stays and `big` is gone. So only
  the copies of `m` matter. Two copies give `m % m = 0`, which removes both but adds a 0 that can never be used again. So `c` copies
  leave `ceil(c / 2)` numbers.

## Approaches

### 1. x % y with y smallest is smaller than y; if some number is not a multiple of the smallest value m, we can make a new smallest value and reduce to 1; otherwise only the copies of m matter, and they pair off, leaving ceil(copies / 2)

**Complexity.** O(n).

<!-- code: smallest_value -->

## The general form

*Operations with `%`: look at the smallest value and whether everything is a multiple of it.*

- 3012 Minimize Length of Array Using Operations.
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- All numbers equal.

## Related problems

- 1979.
