## The task

Users are online at the start. An `OFFLINE` event takes a user offline for 60 time units. A `MESSAGE` event mentions users: `idX` (that user,
even if offline), `ALL` (everyone), `HERE` (everyone online right now). A user mentioned twice counts twice. Return how often each user is
mentioned.

## Background

**Process the events in time order.** At the same time, status changes happen before messages, so `OFFLINE` goes first. Keep the time each user
is online again; a user is online at time `t` if that time is at most `t`.

## Approaches

### 1. Sort the events by time, with OFFLINE before MESSAGE at the same time; keep the time each user comes back online; a message adds 1 to every mentioned user (ALL: everyone, HERE: users online now, idX: that user, repeats count)

**Complexity.** O(e log e + e · u).

<!-- code: sorted_events -->

## The general form

*Event logs: sort by time with a fixed order for ties, then simulate.*

- 3433 Count Mentions Per User.
- 1604 Alert Using Same Key-Card Three or More Times in a One Hour Period.

## Edge cases

- An event exactly 60 units after going offline (the user is back).
- The same user mentioned twice in one message.

## Related problems

- 1604.
