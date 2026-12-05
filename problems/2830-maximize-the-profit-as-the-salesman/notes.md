## The task

Houses are numbered 0 to `n − 1`. Each offer buys a range of houses for some gold. Each house can be sold at most once.
Return the most gold you can earn.

## Background

**DP over houses.** Look at the first `i` houses. The last of them is either not sold (same as for `i − 1` houses), or sold as
the end of some offer. In that case, add the offer's gold to the best for the houses before the offer's start.

Grouping the offers by their last house makes each offer looked at once.

## Approaches

### 1. best[i] = most gold from houses 0..i-1; either house i - 1 is not sold (best[i - 1]), or some offer ends at house i - 1 and adds its gold to best[start]

**Complexity.** O(n + m).

<!-- code: house_dp -->

## The general form

*Choose non-overlapping intervals for the most value: DP over positions, grouping intervals by their end.*

- 2830 Maximize the Profit as the Salesman.
- 1235 Maximum Profit in Job Scheduling.

## Edge cases

- No offers (0).

## Related problems

- 1235.
