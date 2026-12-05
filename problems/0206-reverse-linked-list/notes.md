## The task

Reverse a singly linked list and return the new head. The follow-up asks for both an iterative and a recursive
version.

## Background

The single most reused routine on linked lists: it has already appeared inside problems 25, 92, 143 and 148.
Here it stands alone.

**Iteratively: turn one link per step.** Keep the list split in two parts: `prev` heads the part already
reversed, `cur` heads the part still in original order.

```text
null ← 1 ← 2    3 → 4 → 5 → null
          prev  cur
```

Each step moves one node across: save `cur.next`, point `cur.next` back at `prev`, then advance both. The save
comes first because the assignment destroys the only reference to the rest of the list. When `cur` runs off the
end, `prev` is the new head.

The loop invariant, "`prev` is the reversed prefix, `cur` the untouched suffix, and together they hold every
node", is worth stating; with it the code can be written from scratch rather than recalled.

**Recursively: reverse the rest, then fix one link.** Suppose the list after the head has been reversed. Its new
head is the answer. Its **last** node is the node that used to follow the head, still reachable as `head.next`.
So `head.next.next = head` hangs the old head at the end, and `head.next = null` closes the list. Forgetting the
last assignment leaves a two-node cycle.

The recursive version costs a stack frame per node; for long lists the loop is the right choice.

## Approaches

### 1. Loop with three pointers

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion: reverse the rest, then hang the head behind it

**Complexity.** O(n) time, O(n) stack.

**Choose it when** the follow-up asks for it; it is a good test of thinking about "what does the recursive call
give me back".

<!-- code: recursive -->

## The general form

See [problem 25](../0025-reverse-nodes-in-k-group/README.md): *reverse part of a linked list and stitch it back.*
The whole-list reversal is the building block of:

- 92 Reverse Linked List II, 25 Reverse Nodes in k-Group, 24 Swap Nodes in Pairs.
- 234 Palindrome Linked List, 143 Reorder List, 2130 Maximum Twin Sum: reverse the second half.
- 445 Add Two Numbers II, 369 Plus One Linked List: process from the low end by reversing.
- 2487 Remove Nodes From Linked List: reverse, filter by a running maximum, reverse back.

## Edge cases

- Empty list; a single node.
- Two nodes (the smallest case in which a link actually turns).

## Related problems

- 92 Reverse Linked List II, 25 Reverse Nodes in k-Group, 234 Palindrome Linked List, 24 Swap Nodes in Pairs.
