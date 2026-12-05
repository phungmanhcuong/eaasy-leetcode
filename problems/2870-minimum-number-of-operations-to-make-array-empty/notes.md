## The task

One operation removes two equal numbers, or three equal numbers. Return the fewest operations to empty the array, or −1.

## Background

**Each value is separate.** Count how often each value appears.

- A count of 1 can never be removed: answer −1.
- Otherwise, use as many groups of 3 as possible. Any leftover of 1 or 2 can be fixed by turning one group of 3 into two
  groups of 2 (for example 4 = 2 + 2, 7 = 3 + 2 + 2). In all cases the count is `ceil(count / 3)`.

## Approaches

### 1. Count each value; a value seen once can never be removed; otherwise use as many groups of 3 as possible, which takes ceil(count / 3) operations

**Complexity.** O(n).

<!-- code: groups_of_three -->

## The general form

*Make a count out of 2s and 3s with the fewest pieces: `ceil(count / 3)` (any count except 1).*

- 2870 Minimum Number of Operations to Make Array Empty.
- 2244 Minimum Rounds to Complete All Tasks.

## Edge cases

- A value that appears once (−1).

## Related problems

- 2244.
