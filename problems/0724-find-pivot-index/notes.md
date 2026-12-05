## The task

Return the leftmost index at which the sum of all elements strictly to the left equals the sum of all elements
strictly to the right (an empty side counts as 0), or −1.

## Background

**Prefix sums answer "sum of a range" in O(1).** With `prefix[i]` = sum of the first `i` elements,

```text
sum before i = prefix[i]                 sum after i = prefix[n] − prefix[i + 1]
```

and one pass compares them for every `i`.

**No array is needed.** Only the left sum and the total are used: keep a running `left`, and derive the right
side as `total − left − nums[i]`. Equivalently, the pivot satisfies

```text
2 · left + nums[i] = total
```

**Why not two pointers from both ends.** With negative numbers the sums are not monotone: growing a side can
make it smaller, so a "move the smaller side" strategy has no justification. The prefix-sum formulation makes
no assumption about signs. (With non-negative values a two-pointer balance does work, but gains nothing.)

**Leftmost.** Scanning from the left and returning at the first match gives the leftmost pivot.

The same computation appears as 1991 (find the middle index: identical), 2270 (count valid splits), 2574 (left
and right sum differences) and, in two dimensions or on trees, as "sum of the rest = total − part".

## Approaches

### 1. One running left sum; the right sum is total - left - nums[i]

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: total_minus_left -->

### 2. Explicit prefix sums; compare the sum before i with the sum after i

**Complexity.** O(n) time, O(n) space.

**Choose it when** many range sums are needed afterwards.

<!-- code: prefix_array -->

## The general form

*"The rest" = total − part: one pass after computing the total.*

- 724 Find Pivot Index, 1991 Find the Middle Index in Array.
- 2270 Number of Ways to Split Array (prefix ≥ rest).
- 238 Product of Array Except Self (prefix and suffix products, since division is unsafe).
- 1013 Partition Array Into Three Parts With Equal Sum.
- 303 Range Sum Query - Immutable (the prefix array as a reusable index).

## Edge cases

- Pivot at index 0 (left side empty) or at the last index (right side empty).
- A single element (always a pivot).
- Negative numbers and zeros; several pivots (the leftmost).

## Related problems

- 1991 Find the Middle Index in Array, 303 Range Sum Query - Immutable, 238, 560 Subarray Sum Equals K.
