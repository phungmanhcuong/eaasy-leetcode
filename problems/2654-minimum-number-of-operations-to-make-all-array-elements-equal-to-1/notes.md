## The task

One operation replaces `nums[i]` (or `nums[i + 1]`) with `gcd(nums[i], nums[i + 1])`. Return the fewest operations to make
every number 1, or −1.

## Background

**Once there is a 1, it spreads:** `gcd(1, x) = 1`, so each other number needs one step. With existing 1s, the answer is the
number of non-1s.

**Making the first 1.** Find the shortest subarray whose gcd is 1; a subarray of length `L` needs `L − 1` steps to produce a
1 inside it. Then `n − 1` more steps make everything 1. If no subarray has gcd 1, it is impossible.

## Approaches

### 1. If 1s exist, each other number needs one step from a neighbouring 1; otherwise make a first 1 from the shortest subarray with gcd 1 (length - 1 steps), then spread it (n - 1 more steps); no such subarray means -1

**Complexity.** O(n² log max).

<!-- code: shortest_gcd_one -->

## The general form

*Spreading a value through neighbours: count the cost to create it once, then the cost to spread it.*

- 2654 Minimum Number of Operations to Make All Array Elements Equal to 1.
- 2447 Number of Subarrays With GCD Equal to K.

## Edge cases

- 1s already present.
- The gcd of everything is above 1 (−1).

## Related problems

- 2447.
