## The task

Friends arrive at a party at different times; each takes the smallest-numbered free chair and frees it when they
leave (a chair freed at time `t` can be taken by someone arriving at `t`). Which chair does `targetFriend` get?

## Background

**Simulate in arrival order with two heaps.**

- Chairs in use, ordered by when their friend leaves: before each arrival, free every chair whose friend has left.
- Free chairs, smallest first. If none is free, use the next never-used chair.

Stop as soon as the target friend sits down.

## Approaches

### 1. Go through friends by arrival time; first free every chair whose friend has left (heap by leaving time); then give the smallest free chair (min-heap, or the next new one)

**Complexity.** O(n log n).

<!-- code: free_chairs_heap -->

## The general form

*Give out the smallest free id over time: a heap of free ids plus a heap of "busy until" times.*

- 1942 The Number of the Smallest Unoccupied Chair.
- 1845 Seat Reservation Manager.
- 1882 Process Tasks Using Servers.

## Edge cases

- A chair freed at exactly the arrival time.

## Related problems

- 1845, 1882.
