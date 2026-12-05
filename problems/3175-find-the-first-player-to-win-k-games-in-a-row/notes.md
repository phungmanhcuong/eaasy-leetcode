## The task

Players stand in a queue. The first two play; the stronger one stays at the front, the loser goes to the back. The first player to win `k`
games in a row wins. Return its index.

## Background

**One pass is enough.** The front player meets the others in order. A stronger newcomer takes over with a streak of 1. After one pass, the
strongest player is at the front and wins every game from then on, so if nobody reached `k` wins earlier, the strongest player wins.

## Approaches

### 1. Walk the players in order, keeping the current winner and its streak; a stronger player takes over with streak 1; if no one reaches k wins in one pass, the strongest player wins

**Complexity.** O(n).

<!-- code: winner_streak -->

## The general form

*"Winner stays" games: one pass; after that, the strongest player never loses.*

- 3175 Find The First Player to win K Games in a Row.
- 1535 Find the Winner of an Array Game.

## Edge cases

- `k` bigger than the number of players.

## Related problems

- 1535.
