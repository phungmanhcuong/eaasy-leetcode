## The task

In a row of seats (1 = occupied, 0 = empty; at least one of each), choose an empty seat so that the distance
to the **closest** person is as large as possible. Return that distance.

## Background

**Think in gaps.** The occupied seats cut the row into runs of empty seats. In a run **between two people** at
indices `a < b`, the best seat is the middle, at distance `⌊(b − a) / 2⌋` from the nearer person. A run that
touches **an end of the row** has a person on one side only: sit at the very end, at distance equal to the
run's length.

```text
leading run (before the first person at index f):     f
inner run between a and b:                            (b − a) / 2
trailing run (after the last person at index l):      n − 1 − l
```

One pass with the index of the previous person computes all three kinds. Forgetting that the end runs count in
full (not halved) is the standard mistake.

**The distance-array view.** For every seat compute the distance to the nearest person on the left and on the
right (two sweeps with far-away sentinels, exactly as in problem 821); the answer is the maximum over seats of
the smaller of the two. More memory, no case analysis.

**Follow-ups.** People arriving one at a time, each choosing such a seat (855 Exam Room) needs an ordered
structure of gaps. Placing `k` people to maximise the minimum distance is a binary search on the distance
(1552 magnetic force).

## Approaches

### 1. Measure the runs of empty seats: an inner run of length g offers (g + 1) / 2, a run at an end offers g

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: scan_gaps -->

### 2. Distance to the nearest person on the left and on the right for every seat; take the best empty seat

**Complexity.** O(n) time, O(n) space.

**Choose it when** the general "nearest marker" computation is preferred.

<!-- code: nearest_left_and_right -->

## The general form

See [problem 821](../0821-shortest-distance-to-a-character/README.md).

- 849 Maximize Distance to Closest Person (maximum of the nearest distances).
- 855 Exam Room (repeated online).
- 1552 Magnetic Force Between Two Balls, 2517 (maximise the minimum gap: binary search).
- 605 Can Place Flowers (how many fit with gap 1).
- 1437 Check If All 1's Are at Least Length K Places Away.

## Edge cases

- Empty seats at the start or at the end (counted in full).
- Gaps of even and odd length.
- A single person.

## Related problems

- 855 Exam Room, 821 Shortest Distance to a Character, 605 Can Place Flowers, 1552.
