## The task

There are `n` rooms. Meetings (with different start times) are handled in start order: each uses the free room with the
smallest number; if none is free, it waits for the first room to free up and keeps its length. Return the room that held
the most meetings (the smallest number on ties).

## Background

**Two heaps.**

- Free rooms, ordered by room number.
- Busy rooms, ordered by end time (then room number).

For each meeting, first move every busy room that has finished by the meeting's start back to the free heap. Then take the
smallest free room. If there is none, take the busy room that ends first, and run the meeting right after it, with the
same length.

End times can pass 32 bits after many delays.

## Approaches

### 1. Handle meetings by start time; free rooms sit in a heap by number, busy rooms in a heap by end time; free every room that has finished, then use the smallest free room, or wait for the room that frees first and shift the meeting

**Complexity.** O(m log m + m log n).

<!-- code: free_and_busy_heaps -->

## The general form

*Assign jobs to machines over time: one heap of free machines, one of busy machines by finish time.*

- 2402 Meeting Rooms III.
- 1882 Process Tasks Using Servers.

## Edge cases

- Several rooms finish at the same time (the smallest number first).
- Long chains of delays.

## Related problems

- 1882.
