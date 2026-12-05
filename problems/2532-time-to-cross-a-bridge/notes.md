## The task

`k` workers start on the left side of a one-lane bridge and must move `n` boxes from the right side to the left. Worker `i`
takes `time[i] = [cross to the right, pick up a box, cross to the left, put the box down]`. Only one worker can be on the
bridge at a time. Rules: a worker waiting on the right goes first; among waiting workers, the least efficient one (larger
crossing time, then larger index) goes first; nobody crosses to the right once enough workers have gone for all boxes.
Return the time when the last box reaches the left side.

## Background

**Simulate with four heaps.**

- Waiting on the left, waiting on the right: ordered "least efficient first".
- Busy on the left (putting a box down), busy on the right (picking one up): ordered by when they become free.

**Each step:** first move every worker who has finished their task into the waiting heaps. Then:

- if someone waits on the right, they cross to the left (they carry a box);
- else, if boxes are still to be fetched, the next worker crosses to the right;
- else nobody can move, so jump the clock to the next moment someone becomes free.

The answer is the time when no boxes are left to fetch and nobody is still on the right side.

## Approaches

### 1. Simulate the bridge with four heaps: workers waiting on each side (least efficient first) and workers busy on each side (by finish time); the bridge always lets a right-side worker cross first; jump the clock to the next event when nobody can move

**Complexity.** O((n + k) log k).

<!-- code: four_heaps -->

## The general form

*Event simulations with priority rules: one heap per queue of "ready" items, one per "busy until" list.*

- 2532 Time to Cross a Bridge.
- 2402 Meeting Rooms III.

## Edge cases

- More workers than boxes.
- Ties in efficiency (the larger index goes first).

## Related problems

- 2402.
