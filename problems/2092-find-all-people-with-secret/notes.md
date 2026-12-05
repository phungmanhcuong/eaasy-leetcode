## The task

Person 0 knows a secret and tells `firstPerson` at time 0. Meetings `[x, y, time]` happen; at a meeting, if one person
knows the secret, the other learns it immediately. Meetings at the same time can pass the secret along in a chain.
Return everyone who knows the secret at the end (any order).

## Background

**Time order matters.** Learning the secret after a meeting has happened does not help that meeting. So process
meetings sorted by time, all meetings at one time together.

**Within one time, the secret spreads through connected groups.** Join the people who meet (union-find). Whoever is
now in person 0's group knows the secret.

**Undo the rest.** People who met at this time but did not get connected to person 0 must be reset to their own
group. Otherwise a later meeting could wrongly connect them through an old, finished meeting.

## Approaches

### 1. Sort meetings by time; for each time, join the people who meet in a union-find; afterwards, people at that time who are not connected to person 0 are reset (the secret did not reach them then)

**Complexity.** O(m log m + n).

<!-- code: union_by_time -->

## The general form

*Connections that only count at a moment in time: union-find per time step, then reset what did not stick.*

- 2092 Find All People With Secret.
- 1101 The Earliest Moment When Everyone Become Friends.

## Edge cases

- A chain of meetings at the same time, listed in the "wrong" order.
- A meeting before the person learns the secret.

## Related problems

- 1101.
