## The task

A road has `n` signs; `position[i]` is where sign `i` stands and `time[i]` is the minutes per km from it to the next sign. Do exactly `k` merges.
A merge removes a sign (not the first or last) and adds its time to the next sign's time. Return the least total travel time from the start to the
end.

## Background

**What a kept sign's time becomes.** If signs between two kept signs are removed, their times all flow forward into the next kept sign. So the
time at a kept sign `j` is the sum of the times from just after the previous kept sign up to `j`.

**DP over kept signs.** The state is (this kept sign, the previous kept sign, merges used). Jumping to the next kept sign removes every sign in
between (one merge each) and costs `distance × time at j`. Prefix sums give the time at `j` in O(1).

## Approaches

### 1. After the merges, the speed at a kept sign is the sum of the times from just after the previous kept sign up to it; so DP over (this kept sign, previous kept sign, merges used), jumping to the next kept sign and paying distance times that speed

**Complexity.** O(n³ · k).

<!-- code: kept_sign_dp -->

## The general form

*Remove items whose effect flows into the next kept item: DP over (current kept, previous kept, removals used).*

- 3538 Merge Operations for Minimum Travel Time.
- 1235 Maximum Profit in Job Scheduling.

## Edge cases

- `k = 0` (the plain travel time).

## Related problems

- 1478.
