## The task

Remove every node that has a node with a strictly greater value somewhere to its right. Return the new list.

## Background

**The kept values never go up.** A node survives exactly when nothing to its right is bigger. So walk the list with a stack:
a new node removes every smaller node still on the stack (they now have a bigger node to their right). At the end, the
stack holds the survivors in order.

## Approaches

### 1. Keep a stack of kept nodes whose values never increase; a new node removes every smaller node before it; finally link the stack's nodes in order

**Complexity.** O(n).

<!-- code: decreasing_stack -->

## The general form

See [problem 739](../0739-daily-temperatures/README.md): "a bigger value to the right": a monotonic stack.

- 2487 Remove Nodes From Linked List.
- 739 Daily Temperatures.

## Edge cases

- All values equal (nothing removed).

## Related problems

- 739.
