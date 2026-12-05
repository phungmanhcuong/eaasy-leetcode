## The task

Are there two subarrays of length 2, starting at different positions, with equal sums?

## Background

**Remember the sums seen.** A repeat means yes.

## Approaches

### 1. Walk the neighbouring pairs and remember their sums; a repeated sum means two subarrays of length 2 with equal sums

**Complexity.** O(n).

<!-- code: pair_sums -->

## The general form

*"Any repeat?": a set.*

- 2395 Find Subarrays With Equal Sum.
- 217 Contains Duplicate.

## Edge cases

- Overlapping pairs (they count, as long as they start at different positions).

## Related problems

- 217.
