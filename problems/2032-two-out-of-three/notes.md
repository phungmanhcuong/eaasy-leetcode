## The task

Return the values that appear in at least two of the three arrays (any order).

## Background

**Count each value once per array** (use a set per array), then keep values counted at least twice.

## Approaches

### 1. Turn each array into a set; keep the values that appear in at least two of the three sets

**Complexity.** O(n).

<!-- code: set_membership -->

## The general form

*"In at least k of the groups": count distinct memberships.*

- 2032 Two Out of Three.
- 349 Intersection of Two Arrays.

## Edge cases

- Repeats inside one array (count once).

## Related problems

- 349.
