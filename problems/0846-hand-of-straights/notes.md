## The task

Decide whether a hand of cards can be arranged into groups of exactly `groupSize` cards, each group consisting
of **consecutive values**.

## Background

**The smallest remaining card has no choice.** It cannot be in the middle or at the end of a group (nothing
smaller exists), so it must **start** a group: the group `v, v + 1, …, v + groupSize − 1`. If any of those
values is missing, the answer is no. Otherwise remove the group and repeat. This forced move is the whole
algorithm; greedy is correct because there is never an alternative.

**Process by distinct value with counts.** If the smallest value `v` has `c` copies, **all `c`** must start
groups: remove `c` copies of each of `v … v + groupSize − 1` at once. With a sorted map (or sorting the
distinct values) this costs O(d · groupSize) for `d` distinct values, O(n log n) for the ordering.

**A linear scan after sorting: count open groups.** Walk through the distinct values in increasing order,
keeping the number of groups that are **open** (started but not complete) and, in a queue, how many groups were
started at each of the last `groupSize − 1` values:

- if groups are open, the current value must be exactly the previous value + 1, and there must be at least as
  many copies as open groups;
- the surplus copies start new groups;
- the groups started `groupSize − 1` values ago finish now and leave the open count.

At the end no group may remain open. O(d) after sorting, independent of `groupSize`.

**The same problem:** 1296 (divide array in sets of k consecutive numbers). Its relative 659 (split into
consecutive subsequences of length ≥ 3) needs the "extend before starting" rule because lengths are flexible
there.

## Approaches

### 1. Count the cards; repeatedly take the smallest remaining value and remove a run of groupSize consecutive values

**Complexity.** O(n log n) for ordering plus O(d · groupSize) removals.

**Choose it when** asked this question.

<!-- code: smallest_starts_a_group -->

### 2. Scan the distinct values in order, tracking how many groups are open and when each batch closes

**Complexity.** O(n log n) for sorting, then O(d).

**Choose it when** `groupSize` is large.

<!-- code: open_groups_queue -->

## The general form

See the table in [problem 659](../0659-split-array-into-consecutive-subsequences/README.md).

*Forced greedy: the extreme element has only one possible role.*

- 846 Hand of Straights, 1296 Divide Array in Sets of K Consecutive Numbers.
- 659 Split Array into Consecutive Subsequences.
- 954 Array of Doubled Pairs, 2007 Find Original Array From Doubled Array (the smallest element must pair with
  its double).
- 455 Assign Cookies (the smallest child takes the smallest sufficient cookie).

## Edge cases

- The number of cards not divisible by `groupSize`.
- A gap in the values.
- Several copies of a value (they start several groups).
- `groupSize = 1` (always possible).

## Related problems

- 1296, 659 Split Array into Consecutive Subsequences, 954 Array of Doubled Pairs, 2007.
