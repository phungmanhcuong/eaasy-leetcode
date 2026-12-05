## The task

A frog runs along a 3-lane road from point 0 to point `n`, starting in lane 2. Some points have a rock in one lane.
The frog may jump sideways to another lane at the same point (if that lane has no rock there). Return the fewest
side jumps.

## Background

**Keep the cost for each lane.** At every point, `jumps[lane]` = fewest side jumps to be in that lane here.

- Moving forward to the next point is free, unless the next point has a rock in that lane: that lane becomes
  impossible.
- Then each open lane may also be reached by one side jump from the cheapest lane at this point.

Only 3 numbers are kept from point to point.

## Approaches

### 1. Keep the fewest side jumps to be in each of the 3 lanes at the current point; blocked lanes become impossible, then each lane may also come from the best other lane with one jump

**Complexity.** O(n) time, O(1) space.

<!-- code: three_lanes -->

## The general form

*Few "lanes" moving forward together: DP with one value per lane.*

- 1824 Minimum Sideway Jumps.
- 1463 Cherry Pickup II.

## Edge cases

- No rocks (0).
- A rock in lane 2 right at the start.

## Related problems

- 1463.
