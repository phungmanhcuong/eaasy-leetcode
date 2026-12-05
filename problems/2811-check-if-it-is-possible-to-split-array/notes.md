## The task

You may split an array of length at least 2 into two parts, as long as each part has length 1 or a sum of at least `m`.
Can you split the whole array into single numbers?

## Background

**Look at the last split.** At some point a piece of length 2 must be split. That piece needed a sum of at least `m`
before (unless it is the whole array). So two neighbours must add up to at least `m`.

**And that is enough.** If a pair adds up to at least `m`, peel single numbers off both ends one at a time. Every
remaining piece still contains the pair, so its sum is at least `m`. Arrays of length 1 or 2 always work.

## Approaches

### 1. Arrays of length 1 or 2 can always be split; longer ones can be split exactly when some two neighbours add up to at least m (peel everything else off around that pair)

**Complexity.** O(n).

<!-- code: neighbour_pair -->

## The general form

*"Can it be split all the way down?": think about the last split, then build a plan around it.*

- 2811 Check if it is Possible to Split Array.
- 1663 Smallest String With A Given Numeric Value.

## Edge cases

- Length 2 (always true).

## Related problems

- 1663.
