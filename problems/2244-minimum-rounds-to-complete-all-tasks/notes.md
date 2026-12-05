## The task

Each round you finish 2 or 3 tasks of the same difficulty. Return the fewest rounds to finish all tasks, or −1.

## Background

**Each difficulty is its own problem.** For `c` tasks: `c = 1` is impossible. Otherwise use as many rounds of 3 as
possible. A leftover of 2 is one more round; a leftover of 1 means turning one 3 into two 2s, which is also one more
round. Either way the answer is `⌈c / 3⌉`.

## Approaches

### 1. Count each difficulty; a count of 1 is impossible; any other count c takes ceil(c / 3) rounds of 2 or 3 tasks

**Complexity.** O(n).

<!-- code: rounds_per_count -->

## The general form

*Make a count from parts of size 2 and 3: ⌈c / 3⌉, except c = 1.*

- 2244 Minimum Rounds to Complete All Tasks.
- 2870 Minimum Number of Operations to Make Array Empty.

## Edge cases

- A difficulty that appears once (−1).

## Related problems

- 2870.
