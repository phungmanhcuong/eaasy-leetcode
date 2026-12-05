## The task

Votes are cast at strictly increasing times: `persons[i]` receives a vote at `times[i]`. `q(t)` returns the
candidate leading at time `t` (votes at exactly `t` count); on a tie, the candidate who received the **most
recent** vote among the tied ones leads.

## Background

**Separate the two phases: preprocess once, answer fast.** The leader only changes when a vote is cast. So:

**1. One pass over the votes** computes the leader after each vote and stores it:

```text
count[p] += 1
if count[p] >= best:   best = count[p];  leader = p          (>= implements the tie rule)
leaders[i] = leader
```

The tie rule falls out of `≥`: when the current voter's candidate *reaches* the best count, that candidate has
the most recent vote among the tied ones and takes the lead.

**2. A query is a search in time.** The answer for `t` is the leader after the **last vote at or before
`t`**: find the rightmost index with `times[i] ≤ t` (`upper bound − 1`, `bisect_right − 1`) and read
`leaders[i]`. O(log n).

**The pattern: an offline timeline + binary search by timestamp.** Whenever the state changes only at known
moments and queries ask "what was the state at time t", store the state after each change and binary-search
the timestamps: 981 (time-based key-value store), 1146 (snapshot array), 729-style calendars, 2034 (stock
price fluctuation uses other structures because updates overwrite).

## Approaches

### 1. Record the leader after every vote; a query binary-searches the last vote at or before t

**Complexity.** O(n) to build, O(log n) per query, O(n) space.

<!-- code: leaders_and_binary_search -->

## The general form

*State as a function of time, queried at arbitrary moments: snapshots + binary search.*

- 911 Online Election.
- 981 Time Based Key-Value Store.
- 1146 Snapshot Array.
- 1348 Tweet Counts Per Frequency.
- 2251 Number of Flowers in Full Bloom (two sorted arrays and two searches).

## Edge cases

- Ties (the most recent vote decides).
- A query exactly at a vote's time (that vote counts).
- Queries after the last vote.
- A single vote.

## Related problems

- 981 Time Based Key-Value Store, 1146 Snapshot Array, 704 Binary Search.
