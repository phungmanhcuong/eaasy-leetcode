## The task

One operation picks two positions `i`, `j` and any number `delta`: `source[j]` becomes `delta`, and `source[i]` grows by the old `source[j]` minus
`delta`. Can `source` become `target`?

## Background

**The total never changes.** `source[i] + source[j]` stays the same, so the sum of the array is fixed.

**Everything else is free.** One operation sets `source[j]` to any value we like, with `source[i]` absorbing the difference. Fix every position except
one this way, using that one as the absorber; the last one is then right too, because the sums match. So the answer is "same sum".

## Approaches

### 1. An operation keeps the total sum and can set any one element to any value (the partner absorbs the difference); so the target is reachable exactly when its sum equals the source's sum

**Complexity.** O(n).

<!-- code: same_total -->

## The general form

*"Can moves reach the target?": find what never changes, then show everything else can be reached.*

- 4062 Transform Array Using Pair Operations.
- 1551 Minimum Operations to Make Array Equal.

## Edge cases

- Sums above 2³¹ (use 64-bit totals).

## Related problems

- 1551.
