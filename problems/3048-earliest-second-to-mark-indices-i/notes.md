## The task

In second `s` (from 1 to `m`) you may do one thing:

- lower any `nums[i]` by 1, or
- mark index `changeIndices[s]` if its value is 0, or
- do nothing.

Return the earliest second by which every index can be marked, or −1.

## Background

**Binary search the time.** If everything can be done within `t` seconds, it can also be done within more. So binary search `t`.

**Checking one `t`.** Mark each index as late as possible: at its **last** appearance within the first `t` seconds. That leaves the most
seconds before it for counting down. Walk through the seconds:

- at an index's last chance, we need enough saved-up seconds to have brought it to 0; spend them;
- every other second is saved for counting down.

If some index never appears, it can never be marked.

## Approaches

### 1. If all can be marked by second t, they can by any later second, so binary search t; to check t, mark each index at its last chance (its last appearance up to t), and use every other second to count down; each mark needs its index's count already at 0

**Complexity.** O((n + m) log m).

<!-- code: search_last_chance -->

## The general form

*"Earliest time by which a schedule works": binary search the time, check it greedily with deadlines.*

- 3048 Earliest Second to Mark Indices I.
- 3049 Earliest Second to Mark Indices II.

## Edge cases

- An index that never appears (−1).

## Related problems

- 3049.
