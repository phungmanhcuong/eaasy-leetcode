## The task

Transform `beginWord` into `endWord` by changing one letter at a time, where every intermediate word and the end
word must be in a given list. Return the number of words in the shortest such sequence (both ends counted), or 0
if there is none.

## Background

**An implicit graph.** Words are nodes; two words are joined when they differ in exactly one letter. The question
is the shortest path between two nodes of an unweighted graph, which **breadth-first search** answers: it reaches
nodes in order of distance (problem 102), so the first time the target is taken from the queue, its level is the
answer. The graph is never built; neighbours are generated on demand.

**Generating neighbours.** Two options:

| Method | Cost per word |
|---|---|
| compare with every other word | O(N · L) |
| change each of the L letters to each of 26 others and look the result up in a hash set | O(26 · L · L) |

With N = 5000 words of length L ≤ 10, the second is far cheaper (2600 against 50 000 character operations). A
third way precomputes buckets under wildcard patterns (`h*t`, `*ot`, `ho*`): two words are neighbours exactly
when they share a pattern.

**"Visited" by removal.** A word reached once need not be reached again: BFS found it by a shortest route.
Removing it from the set of unused words both marks it visited and prevents re-queuing.

**Bidirectional search.** A BFS explores a ball around the start whose size grows like `bᵈ` (branching factor
`b`, distance `d`). Two searches, one from each end, meeting in the middle explore about `2 · b^(d/2)`: the
square root. Expanding the **smaller** frontier each round keeps both balls small. It needs a known target and a
symmetric neighbour relation, both of which hold here.

## Approaches

### 1. Breadth-first search, neighbours by changing one letter

**Complexity.** Each word is expanded at most once, generating 26·L candidates of length L: O(N · L² · 26)
character operations with hashing. Space O(N · L).

**Choose it when** asked this question.

<!-- code: bfs -->

### 2. Search from both ends, always expand the smaller frontier

Keep two frontier sets. Each round, expand the smaller one; if a generated neighbour is in the other frontier, a
path is complete.

**Complexity.** The same worst case; typically a small fraction of the nodes is touched.

**Choose it when** the graph is large and the target is known; also the standard optimisation to mention as a
follow-up.

<!-- code: bidirectional_bfs -->

## The general form

*Shortest sequence of moves between two states, each move a small change:* BFS over an implicit graph of states.

| Problem | State | Move |
|---|---|---|
| 127 Word Ladder | a word | change one letter |
| 433 Minimum Genetic Mutation | a gene string | change one character |
| 752 Open the Lock | four digits | turn one wheel one step |
| 773 Sliding Puzzle | a board | slide one tile |
| 1091 Shortest Path in Binary Matrix | a cell | step to a neighbour |
| 126 Word Ladder II | a word | the same, but all shortest paths are wanted |

## Edge cases

- The end word missing from the list: 0.
- The begin word need not be in the list.
- The end word present but not reachable.
- The count is of **words**, one more than the number of changes.

## Related problems

- 126 Word Ladder II, 433 Minimum Genetic Mutation, 752 Open the Lock, 1091 Shortest Path in Binary Matrix.
