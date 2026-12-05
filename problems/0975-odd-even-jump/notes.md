## The task

From index `i` you jump forward repeatedly. On **odd-numbered** jumps (1st, 3rd, …) you go to the index `j >
i` with the **smallest value ≥ arr[i]**; on **even-numbered** jumps to the index with the **largest value ≤
arr[i]**; ties go to the smallest such `j`. A starting index is *good* if the last index can be reached.
Count the good starting indices.

## Background

**Two independent parts.**

**Part 1: where does each jump lead?** For each `i`: `higher[i]` (odd-jump target) and `lower[i]` (even-jump
target). Both are "nearest value on one side among the elements to the right": an ordered-set query
(`ceiling` / `floor` in a `TreeMap`, scanning `i` from right to left), or the following stack technique.

**Monotonic stack over sorted indices.** Sort the indices by value (ties by index). In that list, the target
of `i` is the **first index after it in the list that is larger than `i`** (it has the smallest value `≥
arr[i]`, and lies to the right). "First later element that is larger" is the next-greater-element problem on
the list of indices: one stack pass. For even jumps sort by value descending (ties still by index
ascending).

**Part 2: DP from the right.** Let `odd[i]` / `even[i]` say whether the end is reachable from `i` when the
next jump is odd / even:

```text
odd[n−1] = even[n−1] = true
odd[i]  = even[higher[i]]          (an odd jump is followed by an even one)
even[i] = odd[lower[i]]
```

Jumps only go right, so processing `i` from `n − 2` down to 0 has the targets ready. A start is good iff
`odd[i]`.

**Tie-breaking** (smallest index among equal values) is encoded entirely in the sort keys.

**Reusable pieces.** "Nearest value ≥ x among later elements" (ordered set or sorted-indices stack) appears in
456 (132 pattern), 2454 (next greater element IV), 1438; the alternating two-state DP is that of 376 (wiggle
subsequence) and stock problems.

## Approaches

### 1. Find every index's odd-jump and even-jump target with a monotonic stack over indices sorted by value, then DP from the right

**Complexity.** O(n log n) time (sorting), O(n) space.

<!-- code: sorted_indices_and_dp -->

## The general form

*Jump targets defined by order statistics + reachability DP:*

- 975 Odd Even Jump.
- 1696 Jump Game VI (best score within a window: monotonic deque).
- 1340 Jump Game V (jump over lower bars: DP in increasing height).
- 496 / 503 Next Greater Element (by position instead of by value).
- 2289-style "next element with a property" chains.

## Edge cases

- A single element (it is the end).
- Equal values (a jump to an equal value is allowed for both parities; the nearest one is chosen).
- Strictly decreasing arrays (only the last index, plus none other).
- No valid jump from an index (stuck).

## Related problems

- 496 Next Greater Element I, 456 132 Pattern, 1696, 1340.
