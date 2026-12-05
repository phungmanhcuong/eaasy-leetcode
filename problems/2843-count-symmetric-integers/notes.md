## The task

A number is *symmetric* if it has an even number of digits and the digits of its first half add up to the same as the
digits of its second half. Count the symmetric numbers from `low` to `high`.

## Background

**Check every number.** The range is at most 10⁴ numbers, so test each one directly.

## Approaches

### 1. Go through every number in the range; keep those with an even number of digits whose first half and second half have the same digit sum

**Complexity.** O((high − low) · d).

<!-- code: digit_halves -->

## The general form

*Small range: test each number directly.*

- 2843 Count Symmetric Integers.
- 1295 Find Numbers with Even Number of Digits.

## Edge cases

- Numbers with an odd number of digits (never symmetric).

## Related problems

- 1295.
