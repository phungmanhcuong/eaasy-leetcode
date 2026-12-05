## The task

You can flip the first `i + 1` bits for cost `i + 1`, or the last `n − i` bits for cost `n − i`. Return the cheapest way to
make all bits equal.

## Background

**Look at the boundaries.** Where two neighbouring bits differ, one of them has to change relative to the other. A flip
changes a boundary only if it ends exactly there. So each boundary needs its own flip: flipping everything before it costs
`i`, everything after it costs `n − i`. Pick the cheaper side for each boundary. Different boundaries do not interfere
with each other.

## Approaches

### 1. Every place where two neighbouring bits differ must be fixed by one flip that covers it; flipping the prefix up to it costs i, the suffix from it costs n - i; take the cheaper for each boundary

**Complexity.** O(n).

<!-- code: cheapest_side -->

## The general form

*Flips of prefixes or suffixes: think about the boundaries between different values.*

- 2712 Minimum Cost to Make All Characters Equal.
- 1529 Minimum Suffix Flips.

## Edge cases

- Already all equal (0).

## Related problems

- 1529.
