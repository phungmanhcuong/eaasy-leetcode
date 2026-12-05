## The task

Choose `p` pairs of indexes (no index used twice) so that the largest difference within a pair is as small as possible.
Return that difference.

## Background

**Binary search the answer `d`.** Can we make `p` pairs with every difference at most `d`? If yes, then also for any bigger
`d`.

**Checking one `d` greedily.** After sorting, good pairs are always neighbours. Walk from the left: whenever two neighbours
differ by at most `d`, pair them and skip both. Pairing as early as possible never loses pairs.

## Approaches

### 1. Binary search the largest allowed difference d; after sorting, pair neighbours greedily from the left whenever their difference is at most d; d works if that makes p pairs

**Complexity.** O(n log n + n log max).

<!-- code: search_max_gap -->

## The general form

*Minimise the worst pair: binary search the limit, check with a greedy pairing.*

- 2616 Minimize the Maximum Difference of Pairs.
- 2560 House Robber IV.

## Edge cases

- `p = 0` (0).

## Related problems

- 2560.
