## The task

An array `original` was doubled (every value `x` added `2x`) and shuffled into `changed`. Recover `original`, or
return `[]` if `changed` cannot come from such a doubling.

## Background

**The smallest number must be an original.** Nothing smaller exists that could double to it. So, in sorted order,
take the smallest number still unused, pair it with its double, and remove both. If its double is missing, it is
impossible.

**Zeros pair with zeros** (the double of 0 is 0); the counting handles that.

**Checking.** Any valid order of `original` is accepted.

## Approaches

### 1. Sort; the smallest remaining number must be an original, so pair it with its double and remove both; fail if the double is missing

**Complexity.** O(n log n).

<!-- code: smallest_first -->

## The general form

*Pair items by a rule: start from the extreme that can only pair one way.*

- 2007 Find Original Array From Doubled Array.
- 954 Array of Doubled Pairs.

## Edge cases

- An odd length ([]).
- Zeros.

## Related problems

- 954.
