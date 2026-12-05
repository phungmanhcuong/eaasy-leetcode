## The task

Rob houses along a street. Two neighbouring houses can both be robbed only if their colours differ. Return the most money.

## Background

**Two running totals.** `take` is the best total with the current house robbed; `skip` with it left alone. Robbing house `i` can follow a skipped
house, or a robbed house of a different colour.

## Approaches

### 1. Track the best total when house i is robbed and when it is skipped; robbing i may follow a robbed i - 1 only if their colours differ

**Complexity.** O(n).

<!-- code: take_or_skip -->

## The general form

*House robber with a rule on neighbours: keep one state per choice for the last house.*

- 3840 House Robber V.
- 198 House Robber.

## Edge cases

- One house.
- All colours different (rob everything).

## Related problems

- 198, 213.
