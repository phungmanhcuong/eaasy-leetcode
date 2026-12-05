## The task

Regroup a linked list so that the nodes at odd **positions** (1st, 3rd, 5th, …) come first, followed by the
nodes at even positions, each group in its original order. O(1) extra space and O(n) time are required.

## Background

**Partition a list into two chains, then join them**: the pattern of problem 86 (Partition List), with the
test "is the position odd?" instead of "is the value small?". On a linked list a stable partition costs no
extra memory, because nodes are re-linked instead of moved.

Here the two chains can be threaded **simultaneously**, since the positions alternate: the node after an odd one
is even, and the node after an even one is odd.

```text
odd:   1 ──▶ 3 ──▶ 5
even:  2 ──▶ 4            then  5.next = 2
```

Two tail pointers leapfrog each other:

```text
odd.next  = even.next;   odd  = odd.next        (skip over the even node)
even.next = odd.next;    even = even.next       (skip over the odd node)
```

**The loop condition** `even != null && even.next != null` covers both parities of the length: with an odd
length `even` becomes null; with an even length `even.next` becomes null. In both cases `odd` ends on the last
odd node and is **never null**, which is what the final join `odd.next = evenHead` needs.

**The last even node** automatically ends with `next = null`: its `next` is assigned from `odd.next`, which is
null at the end of the list. (In problem 86, where the chains are built with dummy heads, this termination has
to be written explicitly.)

"Odd" and "even" refer to positions, not to the values stored.

## Approaches

### 1. Thread the odd-position nodes and the even-position nodes into two chains, then join them

**Complexity.** One pass: O(n) time, O(1) space.

<!-- code: two_chains -->

## The general form

*Split a linked list into groups by a rule, keeping order, then concatenate:*

- 86 Partition List (by value, two dummy heads).
- 328 Odd Even Linked List (by position parity).
- 725 Split Linked List in Parts (by counts).
- 2095 Delete the Middle Node, 143 Reorder List (split in the middle, then weave).
- 1669 Merge In Between Linked Lists (cut and splice).

## Edge cases

- Empty list; one or two nodes (nothing changes).
- Even and odd lengths (the two ways the loop ends).

## Related problems

- 86 Partition List, 143 Reorder List, 725 Split Linked List in Parts, 24 Swap Nodes in Pairs.
