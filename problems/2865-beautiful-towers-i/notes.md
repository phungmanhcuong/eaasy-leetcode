## The task

Build towers where tower `i` is at most `heights[i]` tall (and at least 1). The towers must form a *mountain*: they go up to a
peak, then down. Return the largest total height.

## Background

**Try every peak** (`n ≤ 1000`). With the peak fixed, walk left from it: each tower is as tall as possible, but no taller than
its limit and no taller than the tower next to it on the peak side. Do the same to the right. Add them up.

## Approaches

### 1. Try each tower as the peak; walking away from it, each height is the smaller of its own limit and the height next to it; add them up and keep the best

**Complexity.** O(n²).

<!-- code: each_peak -->

## The general form

*Mountain shapes: fix the peak, then each side is a running minimum.*

- 2865 Beautiful Towers I.
- 2866 Beautiful Towers II.

## Edge cases

- All limits equal.

## Related problems

- 2866.
