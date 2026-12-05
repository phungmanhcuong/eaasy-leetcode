## The task

Count the contiguous subarrays of an array of **positive** integers whose product is **strictly less than**
`k`.

## Background

**Positivity gives monotonicity.** All elements are at least 1, so extending a subarray never decreases its
product and shrinking never increases it. That is exactly the condition under which a **variable sliding
window** works: for each right end there is a leftmost valid start, and that start only moves right as the
right end advances.

**Counting with a window.** Maintain the largest window `[left, right]` whose product is below `k`:

```text
for each right:
    product *= nums[right]
    while product >= k:  product /= nums[left];  left += 1
    count += right − left + 1
```

The last line is the counting idiom: *the valid subarrays that **end at `right`** are those starting at
`left, left + 1, …, right`*: `right − left + 1` of them. Summing over all right ends counts each subarray
exactly once (by its right end).

**The guard `k ≤ 1`.** Every product is at least 1, so nothing is below `k`; without the guard the inner loop
would run `left` past `right` (and divide beyond the window). When `k > 1`, the window can always shrink to
empty (product 1 < k), so the loop terminates with `left ≤ right + 1`.

**No overflow.** Before multiplying, the product is below `k ≤ 10⁶`; after multiplying by at most 1000 it is
below 10⁹.

**Alternative.** Logarithms turn products into sums: prefix sums of `log(nums[i])` are increasing, and for each
start a binary search finds the furthest valid end (O(n log n), with floating-point care). The window is
simpler and exact.

**When the window does not apply.** With zeros or negative numbers the product is not monotone; with sums of
arbitrary integers (560) a prefix-sum hash map replaces the window.

## Approaches

### 1. Grow the window to the right, shrink from the left while the product is too large; add the window length

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: sliding_window -->

### 2. From every start extend while the product stays below k

**Complexity.** O(n²) when many elements are 1 (marked slow); otherwise each start extends only about log k
steps.

**Choose it when** a reference is needed.

<!-- code: extend_from_each_start -->

## The general form

*Count subarrays satisfying a monotone condition: for each right end, add the number of valid starts.*

| Problem | Window condition | Added per right end |
|---|---|---|
| 713 Subarray Product Less Than K | product < k | right − left + 1 |
| 2302 Count Subarrays With Score Less Than K | sum · length < k | right − left + 1 |
| 1358 Substrings Containing All Three Characters | contains a, b, c | left (starts that are early enough) |
| 992 Subarrays with K Different Integers | exactly k distinct | atMost(k) − atMost(k − 1) |
| 209 Minimum Size Subarray Sum | sum ≥ target | (minimise the length instead) |

## Edge cases

- `k = 0` or `k = 1` (answer 0).
- An element that is itself ≥ k (it splits the array).
- Runs of ones (they extend windows without changing the product).
- A single element.

## Related problems

- 209 Minimum Size Subarray Sum, 560 Subarray Sum Equals K, 992, 2302.
