## The task

For each index `i`, sort `nums[i..]` from largest to smallest. Count the `i` for which the whole array then equals `target`.

## Background

**Three conditions.** After sorting the part from `i`, the array equals `target` exactly when:

- the part before `i` already equals `target` (it was not touched);
- `target`'s part from `i` is non-increasing (a sorted result always is);
- both parts from `i` hold the same numbers with the same counts.

**Checking them all at once.** A running flag handles the first. Going from the right, a flag handles the second, and a count of "values whose counts
differ" handles the third, updated as each pair of numbers joins.

## Approaches

### 1. Sorting the suffix from i gives target exactly when the part before i already equals target, target's part from i is non-increasing, and both parts from i hold the same numbers; check each condition with a running prefix flag, a suffix flag, and a count of differences from the right

**Complexity.** O(n).

<!-- code: three_conditions -->

## The general form

*"After sorting part of the array, does it equal X?": split into untouched prefix, sorted shape, and same multiset.*

- 4107 Count Valid Suffix Sorts I.
- 4109 Count Valid Suffix Sorts II.

## Edge cases

- `i = 0` (sort everything).

## Related problems

- 4109.
