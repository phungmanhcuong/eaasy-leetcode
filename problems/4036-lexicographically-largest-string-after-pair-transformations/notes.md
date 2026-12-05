## The task

Start with `x` letters `a`. You may replace two equal neighbouring letters with the next letter (`aa → b`, `bb → c`, …, but not `zz`). Return the
largest string you can reach (a longer string wins a tie), for each `x`.

## Background

**Letters as powers of two.** Letter `c` (with `a = 0`) is made of `2^c` original `a`s. Any split of `x` into powers of two, in any order, can be
built: merge each block of neighbours separately.

**Biggest letter first.** The first letter matters most, so make it as big as possible, then the next, and so on. That is `x` written in binary from
the top, except that `z` (2²⁵) cannot grow, so it can repeat: `x div 2²⁵` letters `z`, then the binary digits of the remainder as letters.

## Approaches

### 1. A letter c stands for 2^c original a's, and any split of x into powers of two (up to 2^25 for z) can be built in any order; the largest string takes the biggest letter possible each time, which is x written in binary from the top, with extra z's when x is at least 2^25

**Complexity.** O(30) per number.

<!-- code: greedy_powers -->

## The general form

*Merging equal neighbours into the next size: the result is the binary representation.*

- 4036 Lexicographically Largest String After Pair Transformations.
- 2571 Minimum Operations to Reduce an Integer to 0.

## Edge cases

- `x` at least 2²⁵ (several `z`s).
- `x = 1` (just `a`).

## Related problems

- 2571.
