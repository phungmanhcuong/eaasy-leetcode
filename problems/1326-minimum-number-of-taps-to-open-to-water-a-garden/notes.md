## The task

A garden runs from 0 to `n`. The tap at point `i` waters `[i − ranges[i], i + ranges[i]]`. Open as few taps
as possible to water the whole garden, or return −1.

## Background

**This is the same as video stitching (1024).** Each tap is an interval; cover `[0, n]` with the fewest
intervals.

**Greedy: from what is already covered, take the interval that reaches farthest.** First record, for each
left end, the farthest right end of a tap starting there (clipped to the garden). Then sweep from left to
right like Jump Game II:

```text
farthest = best right end of any tap starting at or before x
if farthest ≤ x: impossible (a gap after x)
if x reached the end of the current coverage: open a tap; coverage = farthest
```

**Why it is optimal.** Among all taps that can extend the watered part, the one reaching farthest leaves
the least work for later; choosing any other can never need fewer taps.

**Related:** 1024 (video stitching), 45 (jump game II), 55.

## Approaches

### 1. For each left end record the farthest right end of any tap; then cover the garden like Jump Game II

**Complexity.** O(n) time and space.

<!-- code: farthest_reach -->

## The general form

See [problem 1024](../1024-video-stitching/README.md): cover a segment with the fewest intervals.

- 1326 Minimum Number of Taps to Open to Water a Garden.
- 1024 Video Stitching.
- 45 Jump Game II.

## Edge cases

- All ranges zero (impossible unless n = 0).
- A gap in the middle (−1).
- One tap covering everything.

## Related problems

- 1024, 45.
