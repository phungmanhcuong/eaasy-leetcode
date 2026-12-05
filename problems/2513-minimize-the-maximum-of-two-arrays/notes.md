## The task

Fill `arr1` with `uniqueCnt1` different positive numbers none divisible by `divisor1`, and `arr2` with `uniqueCnt2`
different positive numbers none divisible by `divisor2`; no number may be in both. Minimise the largest number used.

## Background

**Binary search the largest number `x`.** Using only numbers up to `x` works when:

- at least `uniqueCnt1` of them avoid `divisor1` (`x − x / divisor1`);
- at least `uniqueCnt2` of them avoid `divisor2`;
- together they have enough: the numbers usable by at least one array are those not divisible by **both**, i.e. not by
  the LCM: `x − x / lcm` must be at least `uniqueCnt1 + uniqueCnt2`.

These three checks are enough: numbers usable by only one array go to that array, and the rest can go to either.

## Approaches

### 1. Binary search the largest number used, x; up to x, enough numbers must avoid divisor1, enough must avoid divisor2, and enough must avoid both together (inclusion-exclusion with the LCM)

**Complexity.** O(log(answer)).

<!-- code: search_with_lcm -->

## The general form

*Counting numbers up to x with divisibility rules: x − x/d, and the LCM for "both".*

- 2513 Minimize the Maximum of Two Arrays.
- 878 Nth Magical Number.

## Edge cases

- One divisor is a multiple of the other.
- Very large counts.

## Related problems

- 878.
