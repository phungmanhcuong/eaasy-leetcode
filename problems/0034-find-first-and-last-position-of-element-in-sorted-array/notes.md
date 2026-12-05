## The task

In a sorted array that may contain repeated values, return the first and last index of a target, or `[-1, -1]`
when it is absent. Required time: O(log n).

## Background

**Binary search finds a border, not a value.** The most useful form of binary search is **lower bound**: *the
first index whose value is ≥ x*. It is defined for every `x`, whether present or not (the result can be `n`), and
other questions are expressed with it:

| Question | Expression |
|---|---|
| first index of `x` | `lb(x)`, if that index holds `x` |
| last index of `x` | `lb(x + 1) − 1` |
| number of occurrences of `x` | `lb(x + 1) − lb(x)` |
| where to insert `x` (35) | `lb(x)` |
| how many values are `< x` | `lb(x)` |

**The half-open template.** Search in `[lo, hi)` with `hi = n` to start. The loop keeps this invariant: everything
left of `lo` is `< x`, everything from `hi` on is `≥ x`.

```text
while lo < hi:
    mid = (lo + hi) // 2
    if nums[mid] < x:  lo = mid + 1      # mid is on the "too small" side
    else:              hi = mid          # mid may be the answer: keep it
return lo
```

It always ends (the range shrinks every step), needs no "found" branch, and has no off-by-one decisions left to
make. Learning this one loop removes most binary-search bugs.

Why a linear scan from a hit is not acceptable: with all values equal, walking left and right from the middle is
O(n).

## Approaches

### 1. Lower bound of target and of target + 1

**Complexity.** Two binary searches: O(log n) time, O(1) space.

**Choose it when** asked this question, and whenever a library offers the function (`bisect_left` in Python,
`Collections.binarySearch` is *not* equivalent in Java because it returns an arbitrary hit among duplicates).

> [!NOTE]
> `target + 1` overflows in Java when the target is the largest `int`. The helper takes a `long` so that the
> comparison `nums[mid] < x` is done in 64 bits. Values are integers, which is what makes "first value greater
> than x" equal to "first value ≥ x + 1".

<!-- code: two_bounds -->

### 2. Two searches: leftmost and rightmost hit

Use the classic three-way loop, but on a hit do not stop: remember the index and continue into the left half (for
the first position) or the right half (for the last).

**Complexity.** The same.

**Choose it when** the values are not integers (no `x + 1`), or you find "remember and continue" easier to explain
than half-open ranges.

<!-- code: first_and_last -->

## The general form

*Find the border of a monotone predicate:* given `ok(i)` that is false, false, …, true, true, the first true
index is found by the template above with `ok(mid)` in place of `nums[mid] >= x`. Lower bound is the case
`ok(i) = nums[i] ≥ x`. Others:

- 278 First Bad Version: `ok(i) = isBad(i)`.
- 69 Sqrt(x): last `i` with `i·i ≤ x`.
- 875 Koko Eating Bananas, 1011 Ship Packages: `ok(speed) = "finishes in time"`; the search is over the answer,
  not over an array ("binary search on the answer").
- 4 Median of Two Sorted Arrays: `ok(i)` = "the cut takes too many from the first array".

## Edge cases

- Empty array.
- Target absent: below all, above all, between two values.
- All elements equal to the target.
- The target is the largest representable integer.

## Related problems

- 35 Search Insert Position, 278 First Bad Version, 704 Binary Search, 2089 Find Target Indices After Sorting.
