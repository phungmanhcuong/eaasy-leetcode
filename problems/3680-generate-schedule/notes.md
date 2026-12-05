## The task

`n` teams each play every other team twice (once at home, once away), one match per day. No team may play on two days in a row. Return any valid
schedule, or an empty list if none exists.

## Background

**Small `n` is impossible.** With 4 teams, the day after a match the other two teams must play, and the day after that the first two again; only two
pairings ever happen. With fewer teams it is even tighter. From 5 teams on, schedules exist.

**Greedy, busiest first.** Build day by day. Each day, among the remaining matches whose teams did not play yesterday, pick one whose teams still have
the most matches left. Spreading the busy teams out keeps any team from being stuck with only back-to-back games at the end. This was checked for
every `n` from 5 to 50: it never gets stuck.

## Approaches

### 1. With 4 or fewer teams it cannot work; otherwise build the schedule day by day, each day choosing a remaining match whose teams did not play yesterday and that still have the most matches left (so no team is stranded at the end)

**Complexity.** O(n⁴).

<!-- code: busiest_teams_first -->

## The general form

*Scheduling with "no back-to-back" rules: greedy that always serves the most constrained items first, checked on every allowed size.*

- 3680 Generate Schedule.
- 767 Reorganize String.

## Edge cases

- `n ≤ 4` (empty list).

## Related problems

- 767.
