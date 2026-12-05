## The task

Decide whether the values of a singly linked list read the same forwards and backwards. The follow-up asks for
O(n) time and O(1) extra memory.

## Background

A palindrome check compares the first half with the **reversed** second half. On an array both ends are
reachable and two indices do the job (problem 125). A singly linked list cannot be walked backwards, so one of
two things must happen: copy the values to something indexable, or **make the second half walkable in the right
direction by reversing it**.

The constant-memory solution is a composition of three routines met before, the same pipeline as problem 143:

1. **Middle** by slow/fast pointers (problem 109). With the loop condition `fast.next && fast.next.next`, `slow`
   stops at the last node of the first half; for odd lengths the middle node belongs to the first half and is
   simply never compared.
2. **Reverse** the second half (problem 206).
3. **Compare** node by node, walking as long as the (shorter or equal) second half lasts.
4. **Restore**: reverse the second half again and re-attach it. A function that only answers a yes/no question
   should not leave its argument damaged; in an interview, say so even if you skip the code. (In concurrent
   settings the temporary modification is itself a problem, and the O(n)-memory version is the safe one.)

**Java detail in the array version.** Comparing two `Integer` objects with `==` compares references; it happens
to work for small values (a cache covers −128…127) and fails for large ones. Use `equals`, or unbox to `int`.

## Approaches

### 1. Find the middle, reverse the second half, compare, restore

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** the follow-up is asked.

<!-- code: reverse_second_half -->

### 2. Copy the values to an array, compare from both ends

**Complexity.** O(n) time, O(n) space.

**Choose it when** memory is no concern: shortest, and the list is never touched.

<!-- code: copy_to_array -->

## The general form

See [problem 143](../0143-reorder-list/README.md): *problems that need the back of a singly linked list: split at
the middle and reverse the second half.* And problem 9 for the same "reverse half and compare" idea on the digits
of a number.

## Edge cases

- One node; two nodes.
- Odd and even lengths.
- A difference only in the innermost pair.

## Related problems

- 206 Reverse Linked List, 143 Reorder List, 125 Valid Palindrome, 9 Palindrome Number, 2130 Maximum Twin Sum of
  a Linked List.
