## The task

Cut `nums` into exactly `m` pieces, in order, so that the AND of piece `i` equals `andValues[i]`. A piece's value is its **last** number.
Return the smallest total value, or −1.

## Background

**DP while walking the array.** The state is (which piece we are filling, the AND of that piece so far). For each state, keep the cheapest
total of the pieces already closed.

**Each number `x`:**

- joins the open piece (the AND becomes `a & x`);
- if the AND now equals the target, the piece may close here, adding `x` (its last number) to the total.

**Few states.** AND only removes bits, so the AND of a piece that ends at a given position takes at most about 17 different values. Also,
once a bit that the target needs is gone, the state is useless and can be dropped.

## Approaches

### 1. Walk the array keeping, for each (piece number, AND of the open piece), the cheapest total so far; each number joins the open piece, and if the AND then equals the target, the piece may close and add this number's value; only a few AND values exist at each point

**Complexity.** O(n · m · log V).

<!-- code: and_states -->

## The general form

*DP with an AND (or OR) in the state: the number of different values stays small, so keep them in a map.*

- 3117 Minimum Sum of Values by Dividing Array.
- 1521 Find a Value of a Mysterious Function Closest to Target.

## Edge cases

- Impossible split (−1).

## Related problems

- 1521.
