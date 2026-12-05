## The task

Rotate a linked list to the right by `k` places: the last `k` nodes move to the front. `k` can be far larger than
the list (up to 2·10⁹).

## Background

On an array, rotation moves every element (problem 189). On a linked list **no node moves**: a rotation changes
only where the list starts and ends. Exactly three pointers are involved:

```text
1 -> 2 -> 3 -> 4 -> 5        k = 2
          ^ new tail (next becomes null)
               ^ new head
                    ^ old tail (next becomes the old head)
```

- **Reduce k.** Rotating by the length `n` changes nothing, so only `k mod n` matters; that requires knowing `n`,
  so one counting pass is unavoidable. With `k` up to 2·10⁹ and at most 500 nodes, skipping this step would mean
  millions of pointless laps.
- **Find the new tail.** It is the node at index `n − k − 1` from the front (the `(k+1)`-th from the end).

**The ring trick.** Linking the tail to the head turns the list into a circle. Every rotation of the list is
this same circle cut at a different place; "rotate" becomes "choose the cut". Making a structure circular to
remove end cases is the same idea as the dummy node, applied to the other end.

## Approaches

### 1. Close the list into a ring, then cut

Count the nodes while walking to the tail, link the tail to the head, walk `n − k mod n − 1` steps from the old
head to the new tail, cut after it.

**Complexity.** Two partial passes: O(n) time, O(1) space.

**Choose it when** asked this question: no special case for `k mod n = 0` (the cut lands where the list was
closed).

<!-- code: close_ring -->

### 2. Two pointers k apart

After reducing `k`, use the gap technique of problem 19: a front pointer `k` nodes ahead; when it reaches the
last node, the back pointer is the new tail.

**Complexity.** O(n) time, O(1) space.

**Choose it when** you come from problem 19 and want to reuse its pattern. It needs the explicit `k == 0` return,
because then there is nothing to cut.

<!-- code: two_pointers_gap -->

## The general form

*Re-link a list at a position counted from the end:* count or use a gap, then change a constant number of
pointers.

- 19 Remove Nth Node From End, 1721 Swapping Nodes in a Linked List: the gap technique.
- 189 Rotate Array, 796 Rotate String: rotation on arrays and strings (reversals, or search in `s + s`).
- 1670 / 641 circular deques, Josephus problem (1823): structures that are rings by design.

## Edge cases

- Empty list; a single node.
- `k = 0`, `k = n`, `k` a huge multiple of `n`.
- `k > n` in general.

## Related problems

- 189 Rotate Array, 19 Remove Nth Node From End of List, 725 Split Linked List in Parts, 143 Reorder List.
