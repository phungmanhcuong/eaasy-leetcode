## The task

Video clips `[start, end]` may overlap and can be cut freely. Return the minimum number of clips needed to
cover the whole interval `[0, time]`, or −1 if impossible.

## Background

**Minimum interval cover.** The classic greedy: standing at the end of what is covered so far, among all
clips that **start at or before** that point, take the one that **ends farthest**. Repeat until `time` is
covered; fail if no clip extends the coverage.

**Implementation as Jump Game II (45).** Preprocess `reach[s]` = the farthest end of any clip starting at
`s`. A clip is then a "jump" from `s` to `reach[s]`, and the sweep is the jump-game greedy:

```text
for t in 0 … time − 1:
    farthest = max(farthest, reach[t])
    if farthest ≤ t: impossible                      (a gap right after t)
    if t == currentEnd: count += 1; currentEnd = farthest
```

No sorting is needed: bucketing by start is O(n + T).

**DP alternative.** `need[t]` = fewest clips covering `[0, t]`; a clip with `start < t ≤ end` can be the
last one: `need[t] = min(need[start] + 1)`. O(n · T); it works because `need` is non-decreasing in `t`, so
cutting the previous coverage at exactly `start` loses nothing.

**Three names, one problem.** 1024 (video stitching), 1326 (taps watering a garden), 45 (jump game II): all
"cover `[0, T]` with the fewest intervals". Do not confuse with 435 / 452 (maximum sets of **disjoint**
intervals: sort by end).

## Approaches

### 1. Record the farthest end for every start, then sweep like Jump Game II: extend the current clip only when it runs out

**Complexity.** O(n + T) time, O(T) space.

**Choose it when** asked this question.

<!-- code: farthest_reach_greedy -->

### 2. DP over time: fewest clips needed to cover [0, t]

**Complexity.** O(n · T) time.

**Choose it when** a proof-free formulation is preferred.

<!-- code: dp_over_time -->

## The general form

*Cover a segment with the fewest intervals: farthest reach from the covered prefix.*

- 1024 Video Stitching.
- 1326 Minimum Number of Taps to Open to Water a Garden.
- 45 Jump Game II, 55 Jump Game.
- 435 Non-overlapping Intervals, 452 (the opposite goal: disjoint sets, sort by end).

## Edge cases

- No clip starting at 0.
- A gap in the middle; coverage ending before `time`.
- Clips extending beyond `time` (allowed).
- Clips that only touch (`[0, 3]` and `[3, 6]` cover `[0, 6]`).

## Related problems

- 45 Jump Game II, 1326, 435 Non-overlapping Intervals.
