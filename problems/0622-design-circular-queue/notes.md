## The task

Implement a queue with a fixed capacity `k` as a **circular buffer**: `enQueue`, `deQueue` (both report
success), `Front`, `Rear` (−1 when empty), `isEmpty`, `isFull`. No built-in queue may be used.

## Background

**Why "circular".** A queue in a plain array wastes space: after elements are removed from the front, the
freed cells at the beginning cannot be used unless everything is shifted. A **ring buffer** treats the array as
a circle: when an index runs off the end, it continues at 0. Both ends move forward and the storage is reused
indefinitely, with every operation O(1) and no allocation after construction.

**State: a head index and a count.** With `head` = index of the front element and `size` = number of elements:

```text
slot for a new element:   (head + size) mod k
rear element:             (head + size − 1) mod k
remove the front:         head = (head + 1) mod k;  size −= 1
empty:  size == 0         full:  size == k
```

**The classic difficulty: full versus empty.** If only two indices (head and tail) are kept, `head == tail`
describes both an empty and a full buffer. The standard cures are: keep a **count** (used here), keep one slot
permanently unused (capacity `k + 1`, full when `(tail + 1) mod (k+1) == head`), or keep a boolean flag. The
count is the simplest to reason about.

**Negative modulo.** Moving an index backwards (needed for a deque, problem 641) can produce `−1`; in Java
`(−1) % k` is `−1`, so write `(i − 1 + k) % k`. Computing the rear as `head + size − 1` avoids going negative
whenever `size ≥ 1`.

**Where ring buffers are used:** I/O buffers, producer-consumer queues, sliding windows of the last `k` events
(346 Moving Average), logging, audio processing. The linked-list version is the alternative when the capacity
is not fixed; it allocates on every insertion.

## Approaches

### 1. Fixed array with a head index and a count; positions wrap around with modulo

**Complexity.** O(1) per operation, O(k) memory, no allocation after construction.

**Choose it when** asked this question.

<!-- code: array_head_and_count -->

### 2. Singly linked list with head and tail pointers and a size limit

**Complexity.** O(1) per operation, O(k) memory, one allocation per `enQueue`.

**Choose it when** discussing the trade-off; it is a bounded queue rather than a ring buffer.

<!-- code: linked_list -->

## The general form

*Fixed-capacity sequential structures on an array with modular indices:*

- 622 Design Circular Queue (one end grows, the other shrinks).
- 641 Design Circular Deque (both ends move in both directions).
- 346 Moving Average from Data Stream, 933 Number of Recent Calls (windows over a stream).
- 232 Implement Queue using Stacks, 225 Implement Stack using Queues (other queue constructions).
- 1670 Design Front Middle Back Queue.

## Edge cases

- Operations on an empty queue; inserting into a full queue.
- Capacity 1.
- Indices wrapping around the end of the array more than once.
- The value 0 (must not be confused with "empty").

## Related problems

- 641 Design Circular Deque, 232 Implement Queue using Stacks, 346 Moving Average from Data Stream, 707 Design
  Linked List.
