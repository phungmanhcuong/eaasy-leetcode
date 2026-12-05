## The task

Are all the 1s in the array at least `k` places apart (at least `k` zeros between any two 1s)?

## Background

**Only neighbouring 1s matter.** Remember where the previous 1 was; at each new 1, count the zeros in
between: `i − last − 1`. If it is less than `k`, answer false.

## Approaches

### 1. Remember where the last 1 was; each new 1 must be more than k positions after it

**Complexity.** O(n) time, O(1) space.

<!-- code: last_one_position -->

## The general form

*Gaps between marked positions: remember the previous one.*

- 1437 Check If All 1's Are at Least Length K Places Away.
- 849 Maximize Distance to Closest Person.

## Edge cases

- No 1s or a single 1 (true).
- `k = 0`.

## Related problems

- 849.
