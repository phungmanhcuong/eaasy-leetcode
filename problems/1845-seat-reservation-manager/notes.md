## The task

Seats are numbered `1 … n`. `reserve()` takes the smallest free seat; `unreserve(seat)` frees a seat.

## Background

**Two sources of free seats.** Seats never handed out are `next, next + 1, …`: a counter is enough. Seats that
were returned go into a min-heap. A returned seat is always smaller than `next`, so the heap's smallest seat comes
first when the heap is not empty.

(Putting all `n` seats in a heap at the start also works, but costs O(n) up front.)

## Approaches

### 1. Hand out seats in order with a counter; returned seats go into a min-heap and are handed out first, smallest first

**Complexity.** O(log n) per call.

<!-- code: heap_of_returned -->

## The general form

*Give out the smallest free id: a counter for fresh ids plus a min-heap of returned ones.*

- 1845 Seat Reservation Manager.
- 1606 Find Servers That Handled Most Number of Requests.

## Edge cases

- Several seats returned (the smallest first).

## Related problems

- 1606.
