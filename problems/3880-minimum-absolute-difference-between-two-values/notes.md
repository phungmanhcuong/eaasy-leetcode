## The task

The array holds only 0, 1 and 2. Return the smallest distance between an index holding 1 and an index holding 2, or −1.

## Background

**The closest pair is always neighbours of their kind.** Walking left to right, compare each 1 with the last 2 seen, and each 2 with the last 1 seen.

## Approaches

### 1. Walk once, remembering the last index of a 1 and of a 2; each new 1 or 2 is compared with the last index of the other kind

**Complexity.** O(n).

<!-- code: last_seen -->

## The general form

*Closest pair of two kinds: one pass with the last position of each kind.*

- 3880 Minimum Absolute Difference Between Two Values.
- 2078 Two Furthest Houses With Different Colors.

## Edge cases

- One kind missing (−1).

## Related problems

- 821.
