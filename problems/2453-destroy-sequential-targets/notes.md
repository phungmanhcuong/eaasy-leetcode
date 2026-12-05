## The task

Seeding a machine with `nums[i]` destroys every target equal to `nums[i] + c · space` for `c ≥ 0`. Destroy as many targets
as possible; return the smallest seed that does it.

## Background

**Same remainder, same group.** A seed `x` hits exactly the targets with the same remainder mod `space` that are at least
`x`. Seeding at the **smallest** member of a remainder group hits the whole group.

**So:** count the targets per remainder. The best seed is the smallest value among the biggest groups.

## Approaches

### 1. A machine seeded at x destroys every target with the same remainder mod space that is at least x; so group targets by remainder, pick the biggest group, and seed it at its smallest member (the smallest such value on ties)

**Complexity.** O(n).

<!-- code: remainder_groups -->

## The general form

*"Reachable with steps of k": group by the remainder mod k.*

- 2453 Destroy Sequential Targets.
- 1010 Pairs of Songs With Total Durations Divisible by 60.

## Edge cases

- Several groups of the same size (the smallest seed).

## Related problems

- 1010.
