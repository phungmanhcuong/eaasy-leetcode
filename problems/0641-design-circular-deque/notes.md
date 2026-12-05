## The task

Implement a **double-ended queue** with a fixed capacity `k`: insert and delete at both the front and the rear
(each reporting success), `getFront`, `getRear` (−1 when empty), `isEmpty`, `isFull`.

## Background

[Problem 622](../0622-design-circular-queue/README.md) (circular queue) with both ends movable in both
directions. The ring buffer needs one more index operation: stepping **backwards**.

**State: `head` and `size`** (as in problem 622: a count removes the full/empty ambiguity).

```text
insertFront:   head = (head − 1 + k) mod k;   data[head] = value;   size += 1
insertLast:    data[(head + size) mod k] = value;                    size += 1
deleteFront:   head = (head + 1) mod k;                              size −= 1
deleteLast:                                                          size −= 1
rear element:  data[(head + size − 1) mod k]
```

**Negative modulo.** `head − 1` is −1 when `head` is 0. In Java `−1 % k` is `−1`: add `k` before taking the
remainder. In Python `%` already returns a non-negative result.

**`deleteLast` needs no index change** in this representation: the rear position is derived from `head` and
`size`, so shrinking the size is enough. Representations with explicit `front` and `rear` indices must move
`rear` backwards with the same wrap-around care.

**The linked alternative.** A doubly linked list with two **sentinel** nodes gives O(1) insertion and removal
at both ends with no index arithmetic; two helpers (`insertAfter`, `remove`) serve all four operations. It
allocates a node per element; the array version allocates nothing after construction and is friendlier to the
cache.

Deques are the structure behind sliding-window maximum (239, a monotonic deque), 0-1 BFS, work-stealing
schedulers and undo histories.

## Approaches

### 1. Fixed array with a head index and a count; both ends move with modular arithmetic

**Complexity.** O(1) per operation, O(k) memory.

**Choose it when** asked this question.

<!-- code: array_ring -->

### 2. Doubly linked list with two sentinels and a size limit

**Complexity.** O(1) per operation, one allocation per insertion.

**Choose it when** the capacity is not known in advance, or to show the sentinel technique.

<!-- code: doubly_linked_list -->

## The general form

See [problem 622](../0622-design-circular-queue/README.md).

- 641 Design Circular Deque.
- 239 Sliding Window Maximum, 862 Shortest Subarray with Sum at Least K (monotonic deques).
- 146 LRU Cache (the same sentinel-based doubly linked list, plus a map).
- 1670 Design Front Middle Back Queue (two deques kept balanced).
- 2296 Design a Text Editor (two stacks around a cursor).

## Edge cases

- Capacity 1 (front and rear are the same element).
- Inserting at the front when `head` is 0 (wrap to the end of the array).
- Deleting until empty and inserting again.
- Queries on an empty deque.

## Related problems

- 622 Design Circular Queue, 239 Sliding Window Maximum, 146 LRU Cache, 707 Design Linked List.
