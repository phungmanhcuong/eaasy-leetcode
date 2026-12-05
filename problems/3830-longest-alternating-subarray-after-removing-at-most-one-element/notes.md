## The task

A subarray is *alternating* if its neighbouring comparisons go up, down, up, … (or down, up, down, …), always strictly. You may delete at most one
number first. Return the longest alternating subarray.

## Background

**Runs from both sides.** `end[i]` is the longest alternating run ending at `i`; `start[i]` the longest starting at `i`. Without a deletion, the
answer is the largest `end[i]`.

**Deleting `nums[i]`.** Now `nums[i − 1]` and `nums[i + 1]` become neighbours, with a new comparison between them (they must differ).

- The left run (ending at `i − 1`) can be kept whole only if its last comparison goes the other way; otherwise only `nums[i − 1]` itself stays.
- The same holds for the right run (starting at `i + 1`) and its first comparison.

Add the two kept parts. Deleting an end number never helps.

## Approaches

### 1. For each spot, know the longest alternating run ending there and starting there, plus the direction of their outer comparison; removing nums[i] joins the run ending at i - 1 with the run starting at i + 1, keeping from each side only what still alternates with the new middle comparison

**Complexity.** O(n).

<!-- code: join_around_removed -->

## The general form

*"Delete at most one element" for a longest run: runs ending at each spot, runs starting at each spot, and join them across the gap.*

- 3830 Longest Alternating Subarray After Removing At Most One Element.
- 1493 Longest Subarray of 1's After Deleting One Element.

## Edge cases

- Equal neighbours (runs of length 1).

## Related problems

- 978, 1493.
