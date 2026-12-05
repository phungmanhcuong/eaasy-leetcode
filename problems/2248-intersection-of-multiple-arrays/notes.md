## The task

Return, in increasing order, the values that appear in every one of the arrays. Values do not repeat inside an array.

## Background

**Count arrays per value.** Since values do not repeat within an array, a value appears in all arrays exactly when its
count equals the number of arrays.

## Approaches

### 1. Values are distinct inside each array, so count how many arrays each value appears in; keep the values counted in every array, sorted

**Complexity.** O(total + 1000).

<!-- code: count_appearances -->

## The general form

*Intersection of many lists: count memberships.*

- 2248 Intersection of Multiple Arrays.
- 349 Intersection of Two Arrays.

## Edge cases

- No common values (empty list).

## Related problems

- 349.
