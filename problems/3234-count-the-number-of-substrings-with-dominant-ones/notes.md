## The task

A binary substring is *dominant* if its number of ones is at least the square of its number of zeros. Count the dominant substrings.

## Background

**Only a few zeros are possible.** With `z` zeros we need at least `z²` ones, so `z² + z ≤ n`: `z` is at most about √n (about 200).

**Fix the right end and the number of zeros.** For a right end `r` and a count `z`, the starts that give exactly `z` zeros form one range
between two neighbouring zero positions. Inside that range, a start works if the substring still has at least `z²` ones; that is a simple
upper limit on the start. So each `(r, z)` takes O(1).

## Approaches

### 1. A dominant substring with z zeros needs at least z^2 ones, so z is at most about sqrt(n); for each right end, try every small z, and use the positions of the zeros to count the starts that give exactly z zeros and enough ones

**Complexity.** O(n √n).

<!-- code: count_by_zeros -->

## The general form

*A condition that only allows a few of something (here zeros): loop over that small count, and count the rest with positions.*

- 3234 Count the Number of Substrings With Dominant Ones.
- 1248 Count Number of Nice Subarrays.

## Edge cases

- No zeros (every substring counts).
- No ones (0).

## Related problems

- 1248.
