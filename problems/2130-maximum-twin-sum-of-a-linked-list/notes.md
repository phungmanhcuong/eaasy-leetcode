## The task

A linked list has an even length `n`. Node `i` and node `n − 1 − i` are *twins*. Return the largest sum of a pair of
twins.

## Background

**Twins mirror each other around the middle.** Reverse the second half of the list. Then the first node of each half
are twins, the second nodes are twins, and so on: walk both halves together.

**Finding the middle:** fast and slow pointers. With an even length, the slow pointer stops at the first node of the
second half.

(Copying the values into an array is simpler, but uses O(n) extra space.)

## Approaches

### 1. Find the middle with fast and slow pointers, reverse the second half, then walk both halves together adding the twins

**Complexity.** O(n) time, O(1) space.

<!-- code: reverse_second_half -->

## The general form

See [problem 234](../0234-palindrome-linked-list/README.md): compare a list with its mirror by reversing the second
half.

- 2130 Maximum Twin Sum of a Linked List.
- 234 Palindrome Linked List.

## Edge cases

- Two nodes.

## Related problems

- 234.
