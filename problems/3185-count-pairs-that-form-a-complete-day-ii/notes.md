## The task

Same as [problem 3184](../3184-count-pairs-that-form-a-complete-day-i/README.md), with up to 5 · 10⁵ numbers: count the pairs whose sum is
a multiple of 24.

## Background

**Only remainders matter.** Two numbers add up to a multiple of 24 when their remainders mod 24 add up to 24 (or are both 0). Count the
earlier remainders and look up the partner for each new number.

## Approaches

### 1. Only the remainder mod 24 matters; for each number, count the earlier numbers whose remainder completes it to a multiple of 24

**Complexity.** O(n).

<!-- code: remainder_counts -->

## The general form

*Pairs whose sum is divisible by m: count remainders, look up the complement.*

- 3185 Count Pairs That Form a Complete Day II.
- 1010 Pairs of Songs With Total Durations Divisible by 60.

## Edge cases

- Both remainders 0.

## Related problems

- 1010.
