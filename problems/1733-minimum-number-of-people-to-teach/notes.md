## The task

Users know some languages; two friends can talk if they share a language. You may pick **one** language and
teach it to some users. Return the fewest users to teach so that every pair of friends can talk.

## Background

**Only friendships that cannot talk yet matter.** Collect every user in such a friendship (the "stuck" users).
Friendships that already work need nothing.

**Teach the chosen language to every stuck user who does not know it.** Then every stuck friendship shares that
language. Try each language and take the one that needs the fewest lessons.

(Teaching fewer stuck users never works: each stuck friendship needs both sides to know the chosen language.)

## Approaches

### 1. Collect the users in friendships that share no language; for each language, the ones to teach are the stuck users who do not know it; take the smallest count

**Complexity.** O(friendships · languages + languages · users).

<!-- code: stuck_users -->

## The general form

*Fix several broken links with one shared choice: collect the broken ones, try each choice.*

- 1733 Minimum Number of People to Teach.
- 1615 Maximal Network Rank.

## Edge cases

- Everyone can already talk (0).

## Related problems

- 1615.
