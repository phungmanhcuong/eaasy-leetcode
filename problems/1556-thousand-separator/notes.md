## The task

Write the number with a dot between every group of three digits, counted from the right: `1234` →
`"1.234"`.

## Background

**Put a dot before a digit when a multiple of 3 digits follow it.** With the digit string `s`, the digit at
index `i` has `len(s) − i` digits from itself to the end; a dot goes before it when that is a multiple of 3
(and it is not the first digit).

## Approaches

### 1. Write the digits from the right, adding a dot after every third digit

**Complexity.** O(number of digits).

<!-- code: group_by_three -->

## The general form

*Format numbers in groups: count positions from the right.*

- 1556 Thousand Separator.
- 1694 Reformat Phone Number.

## Edge cases

- Fewer than four digits (no dot).
- Zero.

## Related problems

- 1694.
