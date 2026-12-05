## The task

Split the array (its length is a multiple of 3) into groups of 3, so that in every group the largest and smallest differ by at most
`k`. Return any such split, or an empty list.

## Background

**Sort, then take 3 at a time.** The smallest number must go with two others; the best partners are the next two smallest. Repeating
this gives the tightest groups. If one of them is still too wide, no split works.

**Checking.** Any valid split is accepted.

## Approaches

### 1. Sort and cut into groups of 3 in order; this keeps each group as tight as possible, so if any group spans more than k, no split works

**Complexity.** O(n log n).

<!-- code: sorted_triples -->

## The general form

*Groups of fixed size with a small spread: sort, then cut in order.*

- 2966 Divide Array Into Arrays With Max Difference.
- 846 Hand of Straights.

## Edge cases

- Impossible (empty list).

## Related problems

- 846.
