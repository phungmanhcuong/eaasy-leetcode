## The task

Count the non-empty subarrays of a binary array whose sum equals `goal`.

## Background

Two standard techniques for **counting subarrays with an exact sum**.

**1. Prefix sums and a count map (works for any integers).** `sum(i … j) = P[j+1] − P[i]`. For each end, the
number of valid starts is the number of earlier prefixes with value `P − goal`:

```text
seen = {0: 1};  for x in nums:  P += x;  count += seen[P − goal];  seen[P] += 1
```

Look up **before** inserting the current prefix (otherwise `goal = 0` would count empty subarrays). For a
binary array the prefix sums are at most `n`, so an array can replace the hash map.

**2. "Exactly" = "at most" − "at most one less" (needs non-negative values).** A sliding window cannot count
"exactly `goal`" directly because zeros let many windows share a sum. But "sum ≤ limit" is **monotone**:
shrinking a window keeps it valid. For each right end, the valid starts form a contiguous range
`[left, right]`: add `right − left + 1`. Then

```text
exactly(goal) = atMost(goal) − atMost(goal − 1)            atMost(−1) = 0
```

O(1) extra space.

**Which to use.**

| Situation | Technique |
|---|---|
| negative numbers possible (560) | prefix map only |
| non-negative numbers, exact target | either; the window uses O(1) space |
| "exactly k distinct / k odd numbers" (992, 1248) | at-most difference |

**Third variant.** Track, for each right end, the number of zeros that can be prepended to the minimal window
(the "three pointers" window): the same count in a single pass.

## Approaches

### 1. Count earlier prefix sums equal to (current prefix sum - goal)

**Complexity.** O(n) time, O(n) space.

**Choose it when** the general tool is wanted.

<!-- code: prefix_sum_counts -->

### 2. Sliding window: subarrays with sum at most goal minus those with sum at most goal - 1

**Complexity.** O(n) time, O(1) space.

**Choose it when** constant memory is requested.

<!-- code: at_most_difference -->

## The general form

*Count subarrays with exactly k of something:*

- 930 Binary Subarrays With Sum (sum of a 0/1 array).
- 560 Subarray Sum Equals K (any integers: prefix map).
- 1248 Count Number of Nice Subarrays (k odd numbers: the same problem after mapping to 0/1).
- 992 Subarrays with K Different Integers (at-most difference).
- 974 Subarray Sums Divisible by K, 523 (prefix sums modulo k).

## Edge cases

- `goal = 0` (runs of zeros: `L(L+1)/2` each; `atMost(−1)` must be 0).
- `goal` larger than the number of ones (0).
- Zeros around the ones multiply the count.
- A single element.

## Related problems

- 560 Subarray Sum Equals K, 1248, 992, 974.
