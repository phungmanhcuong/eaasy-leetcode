## The task

Senators of two parties (`R` Radiant, `D` Dire) act in the order of the string, round after round. A senator
who still has rights can **ban** one senator of the other party (who then never acts again) or, if only one
party remains, announce victory. Everyone plays optimally. Predict the winning party.

## Background

**The optimal move is forced.** A senator should ban the opponent who would act **soonest**: that is the
opponent with the most immediate power to do harm; banning anyone later leaves an earlier opponent free to ban
one of your own. So the strategy is greedy: *ban the next opposing senator in turn order* (wrapping around to
the next round).

**Simulating with two queues of positions.** Put the indices of the Radiant senators in one queue and those of
the Dire senators in another. Repeatedly take the front of each queue:

- the one with the **smaller index** acts first, so it bans the other (which is simply dropped);
- the winner will act again in the **next round**: re-insert it with index `+ n`, which places it behind
  everyone who has not acted in the current round.

When one queue is empty the other party wins. Each step removes one senator: O(n) in total.

The "index + n" trick turns a circular process into a linear order of timestamps; the queues always stay sorted
because re-inserted values are larger than everything already there.

**The direct simulation** processes the senators round by round with a counter of "floating bans" against each
party: a senator who meets a pending ban against their own party is removed; otherwise the senator issues a ban
against the other party. Bans carried over to the next round fall on the first opponents of that round, which
is the same greedy. The number of senators shrinks geometrically, so the rounds are cheap overall.

**Why this is not a game-tree search.** Optimal play could in principle require minimax; here an exchange
argument settles the best move once and for all, and the "game" becomes a deterministic process.

## Approaches

### 1. A queue of positions per party; the earlier senator bans the other and re-enters at position + n

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: two_queues -->

### 2. Simulate the rounds with a counter of pending bans against each party

**Complexity.** Each round is linear in the survivors; the survivors shrink quickly.

**Choose it when** you want the round-by-round picture of the same greedy.

<!-- code: pending_bans -->

## The general form

*Circular elimination processes, simulated with queues and timestamps:*

- 649 Dota2 Senate (two parties eliminating each other).
- 1823 Find the Winner of the Circular Game (Josephus: a recurrence, or a queue).
- 950 Reveal Cards In Increasing Order (simulate the process backwards with a deque).
- 933 Number of Recent Calls, 622 (queues as time windows / rings).
- 390 Elimination Game (too large to simulate: track the pattern).

## Edge cases

- Only one party present.
- Equal numbers (the party that moves first wins).
- A minority that moves first; a majority entirely at the end of the string.
- Bans that carry over into the next round.

## Related problems

- 1823 Find the Winner of the Circular Game, 950 Reveal Cards In Increasing Order, 495 Teemo Attacking, 292.
