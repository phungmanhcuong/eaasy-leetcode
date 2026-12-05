## The task

A lock has four wheels with digits 0-9, starting at `"0000"`. One move turns one wheel one notch (0 and 9 are
neighbours). Some combinations are **deadends**: reaching one jams the lock. Return the minimum number of moves
to reach `target`, or −1.

## Background

**An implicit graph.** The 10 000 combinations are nodes; each has 8 neighbours (4 wheels × 2 directions).
Deadends are removed nodes. "Fewest moves" in an unweighted graph is **breadth-first search**: BFS visits
states in order of distance, so the first time the target is dequeued, its distance is minimal.

The graph is never built: neighbours are generated on the fly from the state string.

**BFS essentials.**

- A **visited set**, updated when a state is *enqueued* (not when dequeued), keeps each state in the queue at
  most once. Initialising the visited set with the deadends blocks them with no extra test.
- Check the special starts: `"0000"` may itself be a deadend (−1); the target may be `"0000"` (0).
- Wrap-around: `(digit ± 1 + 10) mod 10`.

**Bidirectional BFS.** Search simultaneously from the start and from the target and stop when the frontiers
touch. Each side only needs to explore to about half the distance; since the number of states within distance
`d` grows quickly with `d`, two half-depth searches visit far fewer states than one full-depth search.
Implementation: keep the two frontiers as sets, always **expand the smaller one**, and return as soon as a
generated neighbour lies in the opposite frontier. It applies whenever the target is known and moves are
reversible (127 Word Ladder, 433 Minimum Genetic Mutation).

**A\*** with the heuristic "sum over the wheels of the circular distance to the target digit" is the informed
alternative; with only 10⁴ states plain BFS is instantaneous.

## Approaches

### 1. Breadth-first search over the 10,000 lock states, never entering a deadend

**Complexity.** At most 10⁴ states × 8 neighbours.

**Choose it when** asked this question.

<!-- code: bfs -->

### 2. Search from both ends, always expanding the smaller frontier

**Complexity.** The same worst case, typically a fraction of the states.

**Choose it when** the state space is large and the goal state is known.

<!-- code: bidirectional_bfs -->

## The general form

*Shortest sequence of moves between two configurations: BFS over states generated on demand.*

| Problem | State | Moves |
|---|---|---|
| 752 Open the Lock | 4 digits | one wheel ± 1 |
| 127 Word Ladder, 433 Minimum Genetic Mutation | a word | change one letter (must be in the list) |
| 773 Sliding Puzzle | board arrangement | slide a tile |
| 1091 Shortest Path in Binary Matrix | cell | 8 directions |
| 815 Bus Routes | stop or route | ride a bus |
| 1345 Jump Game IV | index | ±1 or same value |

## Edge cases

- The start is a deadend; the target equals the start.
- The target (or the start) completely surrounded by deadends.
- Paths that use the 0 ↔ 9 wrap-around.
- The farthest state (`5555`: 20 moves).

## Related problems

- 127 Word Ladder, 433 Minimum Genetic Mutation, 773 Sliding Puzzle, 1091.
