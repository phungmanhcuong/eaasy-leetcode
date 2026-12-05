## The task

Two non-negative integers are stored as linked lists with the **most significant digit first**. Return their
sum as a list in the same form. The follow-up asks not to reverse the input lists.

## Background

Problem 2 is the same task with the **least** significant digit first, where addition simply walks both lists
from their heads. Here the heads are the wrong end: addition starts at the last digits and the carry travels
towards the front, while a singly linked list can only be walked front to back. Something must **reverse the
order of access**.

**A stack reverses.** Push all digits of each number onto a stack; the tops are then the lowest digits. Pop,
add with carry, and since digits are produced lowest first, **prepend** each new node to the result (new node's
`next` = current head). Prepending builds a list back to front in O(1) per node. The inputs are untouched,
which answers the follow-up, at the cost of O(m + n) extra memory.

**Or reverse the lists.** Reverse both inputs (problem 206), add exactly as in problem 2, reverse the result.
O(1) extra space, but the inputs are modified (restore them by reversing again if that matters).

**Recursion** is the third way to reach the tail first: after padding the shorter list (or computing the length
difference), a recursive function returns the carry from the lower digits. It uses the call stack as the
stack.

The addition loop is the one from problems 2, 67 and 415: `while a digit is left or carry is non-zero`.

## Approaches

### 1. Push both lists on stacks, add from the tops, build the result from the back

**Complexity.** O(m + n) time and space.

**Choose it when** the inputs must not be modified.

<!-- code: two_stacks -->

### 2. Reverse both lists, add as in problem 2, reverse the result

**Complexity.** O(m + n) time, O(1) extra space.

**Choose it when** modifying the inputs is allowed.

<!-- code: reverse_add_reverse -->

## The general form

See the positional-arithmetic table in [problem 415](../0415-add-strings/README.md). *A singly linked list must
be processed from its tail:*

- reverse it (206), work, reverse back: 445, 234 Palindrome Linked List, 2816 Double a Number Represented as a
  Linked List;
- copy to a stack or array: 445, 1019 Next Greater Node in Linked List;
- recursion (the call stack): 369 Plus One Linked List, 2487 Remove Nodes From Linked List.

## Edge cases

- Different lengths.
- A carry beyond the longest number (a new head node).
- Zero as an operand.

## Related problems

- 2 Add Two Numbers, 206 Reverse Linked List, 415 Add Strings, 369 Plus One Linked List.
