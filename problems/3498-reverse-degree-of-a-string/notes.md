## The task

Give each letter its position in the reversed alphabet (`a` = 26, …, `z` = 1). Multiply it by the letter's position in the string (starting at 1)
and add everything up.

## Background

**One pass** with the two numbers for each letter.

## Approaches

### 1. Add up (reversed alphabet position) * (1-based position in the string) over all letters; 'a' is worth 26 and 'z' is worth 1

**Complexity.** O(n).

<!-- code: weighted_sum -->

## The general form

*Weighted sums over a string: one pass.*

- 3498 Reverse Degree of a String.
- 1374 Generate a String With Characters That Have Odd Counts.

## Edge cases

- A single letter.

## Related problems

- 1374.
