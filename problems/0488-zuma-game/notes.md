## The task

A row of coloured balls (`board`) and a few balls in hand are given. A move inserts one ball from the hand
anywhere in the row; then every group of **three or more** equal adjacent balls disappears, repeatedly, as long
as such groups form. Return the minimum number of balls that must be inserted to clear the row, or −1.

## Background

**A shortest-path search over game states.** A state is the pair *(row, multiset of balls in hand)*. A move
leads to another state; the goal is any state with an empty row. The fewest moves is the shortest path:
**breadth-first search** with a visited set. With at most 5 balls in hand the depth is at most 5.

**Normalise the state.** The order of the balls in the hand is irrelevant: sort the hand, so that the same
multiset always produces the same key. Without it, the visited set fails to recognise repeated states.

**Generate moves with care: which insertions are worth trying?** Trying every ball in every gap works but is
wasteful; pruning it too eagerly gives wrong answers, and this problem is known for that.

- **Skip duplicates:** the same colour twice from one hand, and inserting a ball *after* an equal ball (the same
  resulting row as inserting it *before* that ball).
- **Useful positions.** A ball should be inserted
  1. **next to a ball of its own colour** (to build or complete a group), or
  2. **between two equal balls of a different colour**.

  Case 2 is the trap. It looks pointless (it breaks up a pair), yet it can be necessary: the inserted ball later
  becomes part of a group formed by a collapse elsewhere, and the two halves of the split pair are then pushed
  together again.

  ```text
  board RRWWRRBBRR, hand WB:
  insert B between the W's?  no: insert W …  the only 2-move solution puts a ball inside a pair of another colour
  ```

  A solution that only ever inserts next to an equal ball returns −1 on such inputs.

**Collapsing.** After an insertion, remove a group of three or more, then **start over**, because the
neighbours of the removed group now touch and may form a new group (a chain reaction). Repeat until nothing
changes.

**The method.** For small puzzle state spaces, BFS over normalised states with a careful move generator is the
dependable tool (compare 773 Sliding Puzzle, 752 Open the Lock). Pruning rules must be justified, not guessed.

## Approaches

### 1. Breadth-first search over (board, hand) with pruned insertions

**Complexity.** Exponential in the hand size; at most 5 levels, each state expanding into (hand colours) ×
(positions) successors, deduplicated by the visited set.

<!-- code: bfs_states -->

## The general form

*Fewest moves in a small puzzle:* BFS over canonical states.

- 488 Zuma Game (insert and collapse).
- 773 Sliding Puzzle, 752 Open the Lock, 433 Minimum Genetic Mutation.
- 1263 Minimum Moves to Move a Box to Their Target Location (state = box + player).
- 546 Remove Boxes, 1047 / 1209 Remove Adjacent Duplicates (collapsing without a hand: DP or a stack).
- 864 Shortest Path to Get All Keys (state = position + keys held).

## Edge cases

- Not enough balls of a needed colour (−1).
- Chain reactions after a removal.
- An insertion between two equal balls of another colour.
- A hand with repeated colours (do not try the same colour twice from one state).

## Related problems

- 546 Remove Boxes, 773 Sliding Puzzle, 1209 Remove All Adjacent Duplicates in String II, 752 Open the Lock.
