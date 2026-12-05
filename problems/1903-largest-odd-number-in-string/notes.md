## The task

Return the largest odd number that is a substring of `num` (no leading zeros in `num`), or `""`.

## Background

**Longer is bigger, so start at the front.** Any substring that starts at the beginning and ends with an odd digit
is odd. The longest one ends at the **last** odd digit.

## Approaches

### 1. A prefix is odd when it ends with an odd digit; the longest such prefix ends at the last odd digit

**Complexity.** O(n).

<!-- code: cut_at_last_odd -->

## The general form

*Largest number from a digit string: keep the prefix, cut at the last valid ending.*

- 1903 Largest Odd Number in String.
- 1881 Maximum Value after Insertion.

## Edge cases

- No odd digit (`""`).

## Related problems

- 1881.
