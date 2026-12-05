## The task

Return every integer `≤ bound` that can be written as `xⁱ + yʲ` with `i, j ≥ 0`, each value once, in any
order.

## Background

**Powers grow fast: enumerate them.** With a base `≥ 2` there are at most `log₂(10⁶) ≈ 20` powers not
exceeding the bound. Two nested loops over the powers of `x` and of `y` visit at most about 400 pairs.

**The trap: base 1.** `1ⁱ = 1` for every `i`: a loop "multiply until the bound is exceeded" never ends. After
handling the single power 1, break out explicitly.

**Duplicates.** Different exponent pairs can give the same sum (`2¹ + 3⁰ = 2⁰ + 2¹` when the bases agree, or
`2² + 3⁰ = 2¹ + 3¹ = 5`): collect the sums in a set.

**Loop on the value, not the exponent.** Keeping the running power (`a *= x`) avoids recomputing powers and
makes the termination test (`a < bound`: the other power is at least 1) immediate.

**Pattern.** *When a search space is exponential in the exponent, it is logarithmic in the bound*: 1780
(check if a number is a sum of powers of three), 2438, 326 (power of three), 2240-style counting.

## Approaches

### 1. Enumerate the powers of x and of y up to the bound and collect the sums in a set

**Complexity.** O(log² bound) time and space.

<!-- code: enumerate_powers -->

## The general form

*Enumerate powers below a bound (mind the base 1):*

- 970 Powerful Integers.
- 1780 Check if Number is a Sum of Powers of Three.
- 326 Power of Three, 342 Power of Four.
- 633 Sum of Square Numbers (two pointers over squares).
- 279 Perfect Squares.

## Edge cases

- `x = 1` or `y = 1` or both.
- `bound < 2` (empty: the smallest sum is 1 + 1).
- Equal bases (duplicate sums).

## Related problems

- 1780, 633 Sum of Square Numbers, 326.
