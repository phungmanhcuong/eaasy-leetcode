## The task

Given `n` (up to 10⁹) and a blacklist of distinct numbers in `[0, n)`, implement `pick()`: return a uniformly
random integer in `[0, n)` that is **not** blacklisted, using as few calls to the random generator as possible.

## Background

**Two approaches that do not work.** Listing the allowed numbers needs O(n) memory (n is 10⁹). Rejection
sampling (draw, retry if blacklisted) is uniform, but needs many draws when most numbers are blocked.

**The idea: make the allowed numbers contiguous.** There are `m = n − b` allowed numbers. Draw `r` uniformly
from `[0, m)`: one call. Now map the `m` possible draws one-to-one onto the `m` allowed numbers.

**Method 1: remap into the tail.** Split `[0, n)` at `m`:

```text
[0, m)   "front": some numbers here are blacklisted, say k of them
[m, n)   "tail":  b numbers, of which b − k are blacklisted, so exactly k are allowed
```

The front has `k` holes and the tail has `k` allowed numbers: pair them up in a hash map. `pick` draws `r`; if
`r` is a hole, return its partner, otherwise `r` itself. Every allowed number is the image of exactly one draw:
uniform. Building walks a pointer through the tail, skipping blacklisted values: O(b) time and memory, O(1)
per pick.

**Method 2: the r-th allowed number by binary search.** Sort the blacklist. The number of allowed values below
`black[i]` is `black[i] − i`. Draw a rank `r`; count how many blacklisted values precede the r-th allowed
number (the first `i` with `black[i] − i > r`, found by binary search, since `black[i] − i` is non-decreasing);
the answer is `r + i`. No map, O(log b) per pick: the same "skip blocks by counting" reasoning as problems 440
and 1539.

**Testing randomness.** A fixed expected output does not exist. The tests draw many samples and check that
(a) no blacklisted or out-of-range number ever appears and (b) each allowed number appears with about the same
frequency (within 7 % at 10 000 expected draws each); for the huge range only validity and spread are checked.

## Approaches

### 1. Draw from [0, n - b); blacklisted numbers in that range are mapped to allowed numbers in the tail

**Complexity.** O(b) to build, O(1) per pick, one random call.

**Choose it when** asked this question.

<!-- code: remap_to_tail -->

### 2. Draw a rank r and binary-search the sorted blacklist for the r-th allowed number

**Complexity.** O(b log b) to build, O(log b) per pick, O(1) extra memory beyond the sorted list.

**Choose it when** no hash map is wanted, or the blacklist is already sorted.

<!-- code: kth_allowed_binary_search -->

## The general form

*Uniform sampling from a set described implicitly: map a contiguous range of ranks onto the set.*

| Problem | Mapping from the drawn rank |
|---|---|
| 710 Random Pick with Blacklist | holes in the front ↔ allowed numbers in the tail; or rank + skipped |
| 528 Random Pick with Weight | prefix sums + binary search |
| 497 Random Point in Non-overlapping Rectangles | prefix sums of areas, then a point inside |
| 519 Random Flip Matrix | virtual swap-with-last (a map of moved indices) |
| 380 Insert Delete GetRandom O(1) | array + index map, delete by swapping with the last |
| 1539 Kth Missing Positive Number | the same `arr[i] − i` count, deterministic |

## Edge cases

- An empty blacklist.
- Only one allowed number.
- The blacklist entirely inside the tail (no remapping needed) or entirely in the front.
- `n` = 10⁹ (no array of size `n`).

## Related problems

- 528 Random Pick with Weight, 519 Random Flip Matrix, 380 Insert Delete GetRandom O(1), 1539.
