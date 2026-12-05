## The task

Alice waters plants from the left end, Bob from the right end, at the same speed, each with their own can. A can is
refilled (instantly) when it holds too little for the next plant. If both reach the same plant, the one with more
water waters it (Alice on a tie). Count the refills.

## Background

**Two pointers from both ends.** Move Alice and Bob towards each other one plant at a time, refilling when needed.

**The middle plant** (odd number of plants): only the fuller can matters. A refill is needed only if even the fuller
can holds too little.

## Approaches

### 1. Alice walks from the left and Bob from the right at the same speed; each refills when the can holds too little for the next plant; at the middle plant, whoever has more water (Alice on a tie) waters it

**Complexity.** O(n).

<!-- code: both_ends -->

## The general form

*Two workers from both ends: two pointers, with a rule for the middle.*

- 2105 Watering Plants II.
- 2079 Watering Plants.

## Edge cases

- One plant.
- A refill at the middle plant.

## Related problems

- 2079.
