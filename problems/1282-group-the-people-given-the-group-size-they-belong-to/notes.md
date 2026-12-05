## The task

Person `i` must be in a group of exactly `groupSizes[i]` people. Split everyone into groups that satisfy
this. Any valid split is accepted (a valid split always exists).

## Background

**People who need the same size can go together.** Keep one "waiting list" per size. Put each person on the
list for their size; as soon as a list holds `size` people, it is a finished group, and a new empty list
starts.

**Why this always works.** The input guarantees that the number of people needing size `s` is a multiple of
`s`, so every list ends exactly full.

**Checking.** Many answers are valid: the tests check that everyone appears once and every group has the
size its members need.

**Related "group by a key" problems:** 49 (group anagrams), 2491 (divide players into teams of equal skill),
1636.

## Approaches

### 1. Collect people by the group size they need; whenever a bucket reaches its size, it becomes a finished group

**Complexity.** O(n) time and space.

<!-- code: buckets_by_size -->

## The general form

*Group items by a key, closing a group when it is complete.*

- 1282 Group the People Given the Group Size They Belong To.
- 49 Group Anagrams.
- 846 Hand of Straights (groups of consecutive values).

## Edge cases

- Everyone in a group of 1.
- Several groups of the same size.
- One group with everyone.

## Related problems

- 49, 846.
