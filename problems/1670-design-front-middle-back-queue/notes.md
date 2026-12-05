## The task

Design a queue that can push and pop at the front, the middle and the back. When there are two middle
positions, use the **front** one. Popping from an empty queue returns −1.

## Background

**Where exactly is the middle?**

- **Pushing**: insert at index `size / 2` (rounded down). With 4 items, the new item becomes the 3rd of 5.
- **Popping**: remove index `(size − 1) / 2`. With 4 items, that is the 2nd one (the front of the two
  middles).

**Simple version: one list.** Inserting or removing in the middle shifts items, so it costs O(n). With at most
1,000 operations this is fine.

**Fast version: two deques.** Keep the front half and the back half in two double-ended queues, with the
front half equal in size or one smaller. Every operation then only touches the ends of the deques, then
moves at most one item between them to rebalance: O(1) each.

## Approaches

### 1. Keep the values in one list; the middle for pushing is index size / 2 and for popping (size - 1) / 2

**Complexity.** O(1) at the back, O(n) at the front and middle.

<!-- code: plain_list -->

## The general form

*Fast access to the middle: two halves kept balanced (two deques or two heaps).*

- 1670 Design Front Middle Back Queue.
- 295 Find Median from Data Stream.
- 641 Design Circular Deque.

## Edge cases

- Popping from an empty queue (−1).
- The middle of an even number of items.

## Related problems

- 295, 641.
