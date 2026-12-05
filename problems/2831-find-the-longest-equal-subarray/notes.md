## The task

Delete at most `k` numbers. Return the length of the longest run of equal numbers you can create.

## Background

**Fix the value.** The run will be made of copies of one value. Look at the positions of that value. Keeping copies number `l`
to `r` (in the list of positions) means deleting everything else between them:

```text
deletions = (idx[r] - idx[l] + 1) - (r - l + 1)
```

**Slide a window over the positions.** Move `r` forward; move `l` forward while the deletions are more than `k`. The best run
for this value is the largest `r − l + 1`. Every index is in one list, so the total work is O(n).

## Approaches

### 1. For each value, list where it appears; slide a window over that list: the numbers to delete between copies l..r are (distance) - (copies); keep the window with at most k deletions and the most copies

**Complexity.** O(n).

<!-- code: window_per_value -->

## The general form

*Longest run of one value after up to k deletions: a sliding window over that value's positions.*

- 2831 Find the Longest Equal Subarray.
- 1004 Max Consecutive Ones III.

## Edge cases

- `k = 0`.

## Related problems

- 1004.
