## The task

Each element has a value and a limit. You may activate an inactive element `i` while fewer than `limit[i]` elements are active, gaining its value.
After an activation, if `x` elements are active, every element with limit `≤ x` becomes inactive for good (active ones too). Return the largest total
value you can gain.

## Background

**Per limit, at most `L` elements.** Elements with limit `L` can only be activated while fewer than `L` are active. As soon as `L` are active, all of
them are switched off. So at most `L` of them count, and you would pick the `L` largest.

**That is reachable.** Go through the limits from small to large. Activate the best elements of the smallest limit; when they get switched off, the
active count drops back, leaving room for the next limit.

## Approaches

### 1. Group the elements by limit; elements with limit L can only be useful while fewer than L are active, so at most L of them can be taken, and taking the L largest values of each group in order of rising limit is always possible

**Complexity.** O(n log n).

<!-- code: top_per_limit -->

## The general form

*Each group allows at most a fixed number of picks: take that many of its best.*

- 3645 Maximum Total from Optimal Activation Order.
- 2542 Maximum Subsequence Score.

## Edge cases

- Fewer elements in a group than its limit (take them all).

## Related problems

- 2542.
