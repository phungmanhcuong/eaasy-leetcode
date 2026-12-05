## The task

Same as [problem 2903](../2903-find-indices-with-index-and-value-difference-i/README.md), but with up to 10⁵ numbers: find
indexes with `|i − j| ≥ indexDifference` and `|nums[i] − nums[j]| ≥ valueDifference`, or return `[-1, -1]`.

## Background

**Only two partners matter.** For a fixed `j`, every index `i ≤ j − indexDifference` is far enough away. The biggest value
difference comes from the smallest or the largest value among them. So keep the index of each, and update them as one more
index becomes allowed with every step of `j`.

**Checking.** Any valid pair is accepted.

## Approaches

### 1. For each j, all indexes i <= j - indexDifference are allowed; keep the index of the smallest and the largest value among them; the best partner for nums[j] is one of those two

**Complexity.** O(n).

<!-- code: far_min_max -->

## The general form

*"Far enough apart and different enough": keep the running min and max of the allowed partners.*

- 2905 Find Indices With Index and Value Difference II.
- 2903 Find Indices With Index and Value Difference I.

## Edge cases

- `indexDifference = 0` (an index can pair with itself).

## Related problems

- 2903.
