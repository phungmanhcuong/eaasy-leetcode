## The task

You may repeatedly remove two neighbouring letters that are next to each other in the alphabet (`a` and `z` count too), in any order and as often
as you like. Return the smallest string, in dictionary order, you can end with.

## Background

**Which ranges can disappear completely?** A range can be removed if its first letter pairs with some letter inside, the part between them can be
removed, and the part after can be removed. That is an interval DP over even-length ranges.

**Smallest string from each position.** `best[i]` is the smallest string you can make from `s[i..]`. Either keep `s[i]` (then `s[i]` + `best[i+1]`),
or remove a whole range starting at `i` and continue after it. Take the smallest option.

## Approaches

### 1. First find every range that can be removed completely (its first letter pairs with some letter inside, with removable parts in between and after); then best[i] is the smallest string you can make from position i: keep s[i], or jump over a removable range that starts at i

**Complexity.** O(n³).

<!-- code: removable_ranges -->

## The general form

*Smallest result of optional pair removals: an interval DP for "can this range vanish", then a suffix DP that picks the best.*

- 3563 Lexicographically Smallest String After Adjacent Removals.
- 3561 Resulting String After Adjacent Removals.

## Edge cases

- Nothing can be removed.
- Removing is possible but not useful.

## Related problems

- 3561.
