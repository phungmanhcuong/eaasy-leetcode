## The task

Count the contiguous non-empty subarrays whose **maximum** lies in `[left, right]`.

## Background

**Classify the elements** relative to the range:

| Element | Role |
|---|---|
| `> right` | forbidden: no valid subarray may contain it |
| in `[left, right]` | at least one is required |
| `< left` | harmless filler: allowed, but not sufficient |

**Method 1: "exactly in range" = "at most right" − "at most left − 1".** The number of subarrays whose maximum
is ≤ `B` is easy: they are the subarrays inside runs of elements ≤ `B`; a run of length `L` contributes
`L(L + 1)/2`, or incrementally "add the current run length at every position". Then

```text
#(left ≤ max ≤ right) = #(max ≤ right) − #(max ≤ left − 1)
```

Turning a two-sided condition into the difference of two one-sided counts is a standard trick (992, 930, 1248,
2444).

**Method 2: count by right end.** For each index `i`, count the valid subarrays **ending at `i`**. Their start
`s` must satisfy:

- `s > lastTooBig` (the last index holding an element `> right`): otherwise a forbidden element is inside;
- `s ≤ lastInRange` (the last index holding an element `≥ left`): otherwise only fillers are inside.

So there are `max(0, lastInRange − lastTooBig)` of them. A forbidden element updates both markers to `i`
(it is also `≥ left`), giving 0, as it should.

Both are single passes with O(1) memory. The "count subarrays ending at each position" formulation is the
workhorse for subarray counting (713, 2444, 1248).

## Approaches

### 1. One pass tracking the last element greater than right and the last element at least left

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: last_positions -->

### 2. Count subarrays with maximum <= right and subtract those with maximum <= left - 1

**Complexity.** O(n) time, O(1) space (two passes).

**Choose it when** the one-sided count is easier to argue.

<!-- code: at_most_difference -->

## The general form

See the counting table in [problem 713](../0713-subarray-product-less-than-k/README.md).

- 795 Number of Subarrays with Bounded Maximum.
- 2444 Count Subarrays With Fixed Bounds (last positions of min, max and of an out-of-range element).
- 992 Subarrays with K Different Integers, 930 Binary Subarrays With Sum (at most − at most).
- 907 Sum of Subarray Minimums (contribution of each element as the extreme: monotonic stack).
- 2104 Sum of Subarray Ranges.

## Edge cases

- Elements above `right` (they cut the array into independent pieces).
- Only fillers (0).
- All elements in range (n(n + 1)/2).
- `left = right`.

## Related problems

- 2444 Count Subarrays With Fixed Bounds, 713 Subarray Product Less Than K, 992, 907.
