## The task

The array has a *dominant* value (more than half of all numbers). Split it at index `i` into `[0..i]` and `[i+1..n−1]` so
that both parts have the same dominant value. Return the smallest such `i`, or −1.

## Background

**Only one value can work.** If a value is more than half of both parts, it is more than half of the whole array. So it must
be the array's dominant value.

**Walk the split point.** Count that value on the left as you go; the right count is the total minus that. Return the first
split where both parts pass the "more than half" test.

## Approaches

### 1. Only the overall dominant value can be dominant on both sides; walk the split point, counting it on the left, and return the first split where it is more than half of both parts

**Complexity.** O(n).

<!-- code: left_right_counts -->

## The general form

*Split points with a "both sides" rule: running counts on the left, total minus that on the right.*

- 2780 Minimum Index of a Valid Split.
- 169 Majority Element.

## Edge cases

- No valid split (−1).

## Related problems

- 169.
