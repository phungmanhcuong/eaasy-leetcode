## The task

Robots move right at constant speeds. When two robots or groups come within `distance`, they merge; a group then takes the position and speed of its
rightmost robot. Return the number of groups at the end.

## Background

**Merging means disappearing.** A group is just a point at its rightmost robot. When a robot (or group) catches the one ahead, it disappears into it,
and the front one keeps moving as before. A slow robot right behind a fast one gets carried along at the fast speed.

**When does each robot disappear?** Go from right to left. Robot `i` first faces the nearest robot `j` ahead. It catches `j` at the time the gap shrinks
to `distance` (at once if it is already that close; never if `i` is not faster and too far). This only counts if it happens no later than the time `j`
itself disappears. Otherwise, once `j` is gone, the front ahead of `i` is whatever `j` merged into: the next robot on the stack. So pop `j` and try
again.

Robots that never disappear lead the final groups. This is the same stack idea as "Car Fleet II". Times are fractions, compared exactly by
cross-multiplying.

## Approaches

### 1. A group sits at its rightmost robot and moves at its speed, so a robot that merges into the one ahead simply disappears into it; going from right to left, find when each robot disappears: keep a stack of the robots ahead, skip those that vanish before this robot reaches them, and the robots that never disappear are the final groups

**Complexity.** O(n): each robot is pushed and popped once.

<!-- code: absorb_times_stack -->

## The general form

*Collisions where the front one survives: a right-to-left stack with "time this one disappears".*

- 4045 Count Robot Groups.
- 1776 Car Fleet II.

## Edge cases

- Robots already within `distance` at the start (they merge at time 0, all at once).
- A robot that cannot catch the next robot, but can catch what that robot later merges into.

## Related problems

- 1776, 853.
