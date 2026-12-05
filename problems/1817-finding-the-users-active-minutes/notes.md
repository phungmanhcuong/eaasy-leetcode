## The task

Each log is `[user, minute]`. A user's *active minutes* are the number of **different** minutes they appear in.
Return an array where position `j` (counting from 1) is the number of users with exactly `j` active minutes.

## Background

**A set of minutes per user**, then count the set sizes.

## Approaches

### 1. Collect each user's distinct minutes in a set; count how many users have each number of active minutes

**Complexity.** O(n).

<!-- code: minutes_per_user -->

## The general form

*Group, deduplicate, then count group sizes.*

- 1817 Finding the Users Active Minutes.
- 1748 Sum of Unique Elements.

## Edge cases

- The same minute logged twice (counts once).

## Related problems

- 1748.
