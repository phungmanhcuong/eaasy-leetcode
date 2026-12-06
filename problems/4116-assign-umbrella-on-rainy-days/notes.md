## The task

Each day, Alice needs the umbrella if it rains today and tomorrow; Bob needs it if it rains today. If only one needs it, they get it. If both do, it
goes to whoever has had it fewer times (Alice on a tie). Return who gets it each day.

## Background

**Follow the rules day by day**, keeping both counts.

## Approaches

### 1. Go day by day: work out who needs the umbrella, give it by the rules, and update the counts

**Complexity.** O(n).

<!-- code: follow_the_rules -->

## The general form

*Rule-by-rule simulation with a small state.*

- 4116 Assign Umbrella on Rainy Days.
- 2073 Time Needed to Buy Tickets.

## Edge cases

- The last day (Alice never needs it: there is no next day).

## Related problems

- 2073.
