## The task

Rearrange the digits of `num` (keeping its sign, no leading zeros) to make it as small as possible.

## Background

**Positive numbers:** smallest digits first. But the first digit cannot be 0, so swap the smallest non-zero digit to
the front; the zeros then follow right after it.

**Negative numbers:** the smallest negative number has the **largest** absolute value, so sort the digits from large to
small.

## Approaches

### 1. Positive: digits from small to large, but swap the first non-zero digit to the front; negative: digits from large to small (that is the most negative); zero stays zero

**Complexity.** O(d log d) for `d` digits.

<!-- code: arrange_digits -->

## The general form

*Smallest or largest number from given digits: sort them, fix the leading zero.*

- 2165 Smallest Value of the Rearranged Number.
- 179 Largest Number.

## Edge cases

- 0.
- Negative numbers.
- Many zeros.

## Related problems

- 179.
