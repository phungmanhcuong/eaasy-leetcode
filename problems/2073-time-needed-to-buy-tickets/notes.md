## The task

People stand in a line; each wants some number of tickets. Buying one ticket takes one second, then that person goes to
the back of the line (or leaves if done). How many seconds until person `k` has all their tickets?

## Background

**Count tickets instead of simulating.** Person `k` finishes in round `tickets[k]`. By then:

- each person before `k` (and `k` itself) has had `tickets[k]` turns, so they bought `min(their tickets, tickets[k])`;
- each person after `k` has had one turn fewer, since the last round stops at `k`.

Every ticket bought is one second, so the answer is the sum.

## Approaches

### 1. Person k buys their last ticket in round tickets[k]; everyone before them (or at k) buys min(t, tickets[k]) tickets by then, everyone after buys min(t, tickets[k] - 1); each ticket is one second

**Complexity.** O(n).

<!-- code: count_per_person -->

## The general form

*Round-robin queues: count how many turns each person gets instead of simulating.*

- 2073 Time Needed to Buy Tickets.
- 1823 Find the Winner of the Circular Game.

## Edge cases

- `k` at the front or the back.

## Related problems

- 1823.
