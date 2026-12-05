## The task

Start with the numbers 1 to `n`. Repeat until one number is left: delete every second number counting from the left (the 2nd, 4th, …), then every
second number counting from the right, and so on. Return the last number.

## Background

**The list stays evenly spaced.** Keep only its first number, the gap between neighbours, and how many numbers are left. Each round keeps every other
number: the gap doubles and the count becomes `⌈count / 2⌉`.

**When does the first number change?** Counting from the left, the first number always stays. Counting from the right, the first number is deleted
exactly when the count is even.

## Approaches

### 1. The numbers left always form an evenly spaced list; keep its first number, the gap and the count; deleting every second number doubles the gap, and the first number only changes when deleting from the right with an even count

**Complexity.** O(log n).

<!-- code: track_head -->

## The general form

*Repeated "delete every second item": track the first item, the gap and the count instead of the list.*

- 3782 Last Remaining Integer After Alternating Deletion Operations.
- 390 Elimination Game.

## Edge cases

- `n = 1`.

## Related problems

- 390.
