## The task

A sorted array of distinct integers is given. Describe it as the shortest list of ranges that covers exactly its
numbers: a range of one number is written `"a"`, a longer one `"a->b"`.

## Background

**Group consecutive elements: the two-index run scan** of problem 38.

```text
i = 0
while i < n:
    j = i
    while j + 1 < n and a[j + 1] continues the run of a[j]:  j += 1
    emit the run a[i..j]
    i = j + 1
```

Here "continues the run" means `a[j + 1] == a[j] + 1`. Each element is visited once by `j`: linear, in spite of
the nested loops. The shape has no "flush after the loop" step, the usual source of a missing last group in the
one-index version.

**Formatting is a separate, tiny decision.** A run of length 1 prints as one number, a longer run as
`first->last`. Keeping "find the run" and "print the run" apart keeps both trivial.

**Overflow.** Values cover the whole 32-bit range. Testing `nums[j + 1] − nums[j] == 1` overflows for the pair
(−2³¹, 2³¹ − 1); testing `nums[j + 1] == nums[j] + 1` overflows when `nums[j]` is the largest `int` (and then
wraps to the smallest, which cannot be the next element of a sorted array, but relying on that is fragile).
The Java code guards the comparison explicitly; Python integers do not overflow.

## Approaches

### 1. Two-index scan over runs of consecutive numbers

**Complexity.** O(n) time; O(1) extra space besides the output.

<!-- code: run_scan -->

## The general form

See [problem 38](../0038-count-and-say/README.md): *process a sequence run by run.* What defines a run varies:

| Problem | A run continues while |
|---|---|
| 228 Summary Ranges | the next value is the current plus one |
| 443 String Compression, 38 Count and Say | the next symbol is equal |
| 163 Missing Ranges | (the complement: report the gaps between runs) |
| 56 Merge Intervals | the next interval starts inside the current block |
| 830 Positions of Large Groups, 1446 Consecutive Characters | equal characters; report long runs or the longest |
| 352 Data Stream as Disjoint Intervals | the same ranges, maintained while numbers arrive |

## Edge cases

- Empty array; one number.
- One range covering everything; no two numbers consecutive.
- Negative numbers (the output is `"-3->-1"`).
- The extreme 32-bit values.

## Related problems

- 163 Missing Ranges, 352 Data Stream as Disjoint Intervals, 56 Merge Intervals, 128 Longest Consecutive
  Sequence.
