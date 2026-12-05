## The task

The pulse of an array is `a[0] − a[1] + a[2] − …`. You may rotate one subarray `nums[l..r]` left by one step (at most once). Return the largest pulse.

## Background

**What the rotation changes.** Let `s(i)` be the sign at index `i` (+ for even, − for odd). After the rotation, every element from `l + 1` to `r` moves
one place left, so its sign flips: each changes the pulse by `−2 · s(i) · nums[i]`. And `nums[l]` moves from sign `s(l)` to sign `s(r)`.

So with `Q[i]` = the running sum of `−2 · s(t) · nums[t]`, the gain is `Q[r] − Q[l] + nums[l] · (s(r) − s(l))`.

**Best left end for every right end.** For a fixed `r`, only `s(r)` (two possible values) links the two ends. Keep the best `−Q[l] + nums[l] · (s − s(l))`
for `s = +1` and `s = −1` among earlier `l`. Then each `r` is O(1). Doing nothing gains 0.

## Approaches

### 1. Rotating nums[l..r] left by one moves every element after l one step left (its sign flips) and sends nums[l] to r; write the gain as (prefix of -2 * sign * value from l + 1 to r) plus nums[l] times (sign at r - sign at l), and for every r keep the best l seen so far for each parity of r

**Complexity.** O(n).

<!-- code: best_rotation_gain -->

## The general form

*Best single operation on a range: write the gain as (something about r) + (something about l), then keep the best l while sweeping r.*

- 4058 Maximum Pulse Value After One Subarray Rotation.
- 1031 Maximum Sum of Two Non-Overlapping Subarrays.

## Edge cases

- One number (no rotation possible).
- Every rotation makes it worse (do nothing).

## Related problems

- 1749.
