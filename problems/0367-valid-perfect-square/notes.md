## The task

Decide whether a positive integer is a perfect square, without using a library square-root function.

## Background

[Problem 69](../0069-sqrtx/README.md) (integer square root) followed by one multiplication: `num` is a perfect
square exactly when `r · r == num` for `r = ⌊√num⌋`. Both methods of problem 69 apply.

**Binary search on the root.** The function `r ↦ r²` is increasing, so search `r` in `[1, num]`: compare `mid²`
with `num` and discard half of the range. Here an **exact-match** search is natural (three outcomes: equal,
too small, too large), unlike problem 69 where the last candidate that is not too large was wanted.

**Newton's iteration.** Start with `r = num` and repeat `r ← (r + num / r) / 2` while `r² > num`. With integer
division the sequence decreases to `⌊√num⌋` and stops there; the number of correct digits roughly doubles per
step, so a handful of iterations suffice.

**Overflow.** `mid · mid` exceeds 32 bits when `mid` is above 46 340: use `long` in Java (or compare
`mid` with `num / mid`, taking care with the remainder).

**Why not floating point?** `Math.sqrt` on a 32-bit value followed by a check `r·r == num` is in fact safe (a
double represents these integers exactly), but the task excludes it, and for 64-bit inputs the rounded result
can be off by one: integer methods are the robust habit.

**A curiosity.** Squares are sums of consecutive odd numbers: 1, 1+3, 1+3+5, … Subtracting 1, 3, 5, … until
reaching zero (or going below) also decides the question, in O(√n) steps.

## Approaches

### 1. Binary search for a root r with r * r == num

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search -->

### 2. Newton's iteration for the integer square root, then check

**Complexity.** O(log n) in the worst case, far fewer steps in practice.

**Choose it when** you want the fastest converging method.

<!-- code: newton -->

## The general form

See [problem 69](../0069-sqrtx/README.md): *invert a monotone function on the integers by binary search.*
Relatives: 633 Sum of Square Numbers (two pointers over roots), 279 Perfect Squares, 1954 / 2485 (find the
integer where a monotone formula crosses a value), 50 Pow(x, n).

## Edge cases

- 1 (a square); 2 and 3 (not).
- The largest 32-bit integer and the largest square below it (overflow of `mid²`).

## Related problems

- 69 Sqrt(x), 633 Sum of Square Numbers, 279 Perfect Squares, 319 Bulb Switcher.
