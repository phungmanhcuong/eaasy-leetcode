## The task

Houses stand at positions along a street. Place `k` mailboxes; each house uses its nearest mailbox. Return the
smallest possible total distance from houses to their mailboxes.

## Background

**Each mailbox serves a block of neighbouring houses.** After sorting the houses, the houses that share a
mailbox are next to each other. So the question becomes: how to cut the sorted houses into `k` blocks.

**Where should one mailbox go for one block? At the median house.** Moving the mailbox toward the side with
more houses always lowers the total, so the best spot is the middle house. The cost of a block is then easy
to build up: the cost for houses `i..j` equals the cost for `i+1..j−1` plus `h[j] − h[i]` (the two outer
houses are that far apart, and the mailbox sits between them).

**Then a cutting DP.** `best[m][i]` = cheapest way to serve the first `i` houses with `m` mailboxes. Try every
start of the last block:

```text
best[m][i] = min over start of  best[m−1][start] + cost[start][i−1]
```

**Related "split into k groups" DPs:** 410 (split array largest sum), 1335, 813.

## Approaches

### 1. Sort the houses; one mailbox for a block of houses goes at the block's median; best[i][k] = cheapest way to serve the first i houses with k mailboxes

**Complexity.** O(n² · k) time, O(n²) space.

<!-- code: dp_groups_with_median -->

## The general form

*Split sorted items into k groups, each with its own cost: DP over (groups used, items covered).*

- 1478 Allocate Mailboxes.
- 410 Split Array Largest Sum.
- 1335 Minimum Difficulty of a Job Schedule.
- 462 Minimum Moves to Equal Array Elements II (the median fact).

## Edge cases

- As many mailboxes as houses (0).
- One mailbox (the median of all).
- Houses not given in order.

## Related problems

- 410, 462.
