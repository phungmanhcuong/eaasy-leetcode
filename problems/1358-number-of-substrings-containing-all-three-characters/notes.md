## The task

The string contains only `a`, `b` and `c`. Count the substrings that contain **at least one of each**.

## Background

**Count by the end position.** Fix where the substring ends, at index `i`. It contains all three letters
exactly when it starts at or before the **last** place each letter was seen. The tightest of those is the
oldest one: `min(last[a], last[b], last[c])`. Every start from 0 up to that index works:

```text
substrings ending at i = min(last positions) + 1        (0 if a letter has not appeared yet)
```

Add this up over all `i`. One pass, no window to shrink.

**Same idea as a sliding window** where you count "all starts that still work" instead of the longest
window: 2962, 2537, 1248.

## Approaches

### 1. For each end position, every start up to the smallest last-seen position of a, b, c gives a valid substring

**Complexity.** O(n) time, O(1) space.

<!-- code: last_positions -->

## The general form

*Count substrings that contain everything needed: for each end, count the valid starts.*

- 1358 Number of Substrings Containing All Three Characters.
- 2962 Count Subarrays Where Max Element Appears at Least K Times.
- 76 Minimum Window Substring.

## Edge cases

- A letter missing everywhere (0).
- All three letters only at the end.

## Related problems

- 2962, 76.
