## The task

A game on an undirected graph: the mouse starts at node 1, the cat at node 2, the hole is node 0. They move
alternately (mouse first) to an adjacent node; the cat may not enter the hole. The **mouse wins** by reaching
the hole, the **cat wins** by reaching the mouse's node, and if a position repeats with the same player to
move the game is a **draw**. With optimal play return 1 (mouse), 2 (cat) or 0 (draw).

## Background

**Why ordinary minimax recursion fails.** The game graph has cycles (the players can walk back and forth), so
a depth-first "who wins from here" recursion never terminates, and cutting it off at an arbitrary depth gives
a result that is hard to justify. The correct tool for games with cycles is **retrograde analysis**: start
from the positions whose outcome is known and work **backwards**.

**States.** `(mouse position, cat position, whose turn)`: at most `50 · 50 · 2`.

**Terminal states.** The mouse on node 0: mouse wins. Mouse and cat on the same node: cat wins.

**Backward propagation rules.** For a state `S` with player `P` to move:

- if **some** move leads to a state already known as a win for `P`, then `S` is a win for `P`;
- if **every** move leads to a state known as a win for the opponent, then `S` is a win for the opponent;
- otherwise nothing is known yet.

**Implementation: BFS from the terminal states with counters.** Each state keeps the number of moves not yet
shown to be losing. Process a queue of decided states; for each, look at its **predecessors** (the states from
which one move leads to it: the *other* player moved, so vary the other player's position over the
neighbours):

- predecessor's mover is the winner of the decided state → the predecessor is decided (a winning move exists);
- otherwise decrement the predecessor's counter; at zero it is decided as a loss for its mover.

States never decided when the queue empties are **draws**: neither player can force a win, so each can avoid
losing forever. The answer is the colour of `(1, 2, mouse to move)`.

This is how endgame tablebases for chess are computed, and the same algorithm solves 1728 (Cat and Mouse II)
and any finite two-player game with possible cycles.

**Legal-move details.** The cat cannot move to node 0: exclude it both from the cat's move count and from the
predecessor generation.

## Approaches

### 1. Colour the terminal states and propagate backwards: a state wins if some move reaches a win, loses if all moves reach losses; the rest are draws

**Complexity.** O(n² states × n moves) = O(n³) time, O(n²) space.

<!-- code: retrograde_bfs -->

## The general form

*Two-player games on a graph of positions:*

| Game graph | Method |
|---|---|
| acyclic (positions only shrink) | memoised minimax: 486, 877, 1140, 464 |
| cycles possible, draws allowed | retrograde analysis from terminal states: 913, 1728 |
| decided by an invariant | parity / symmetry argument: 292, 810, 1025 |
| impartial sums of games | Sprague-Grundy numbers: 1908, 294 |

## Edge cases

- The mouse adjacent to the hole (wins at once).
- The mouse forced to step onto the cat.
- Positions where the mouse can avoid the cat forever but cannot reach the hole (draw).
- The cat's restriction (never node 0).

## Related problems

- 1728 Cat and Mouse II, 877 Stone Game, 464 Can I Win, 789 Escape The Ghosts.
