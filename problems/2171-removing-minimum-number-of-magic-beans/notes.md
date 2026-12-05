## The task

Bags hold beans. Remove beans (never add) so that every non-empty bag has the same number. Return the fewest beans to
remove.

## Background

**The final level equals one of the bag sizes.** If the non-empty bags end up with `L` beans each, then every bag smaller
than `L` must be emptied and every bag of at least `L` is cut down to `L`. Raising `L` to the next bag size never hurts,
so try only the bag sizes.

**Sort.** With sorted sizes, choosing level `b[i]` keeps `b[i] · (n − i)` beans. Remove the rest: `total − best kept`.

## Approaches

### 1. Sort the bags; if the bags that stay are cut down to the size of bag i, every smaller bag is emptied; the beans kept are size[i] * (number of bags from i on); remove total minus the best kept

**Complexity.** O(n log n).

<!-- code: sort_and_level -->

## The general form

*Make values equal by only decreasing: the target is one of the values; sort and try each.*

- 2171 Removing Minimum Number of Magic Beans.
- 1887 Reduction Operations to Make the Array Elements Equal.

## Edge cases

- One bag (0).
- Totals above 32 bits.

## Related problems

- 1887.
