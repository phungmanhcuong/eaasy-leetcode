## The task

As in problem 127, change one letter at a time from `beginWord` to `endWord` through words of a list. Return
**every** shortest transformation sequence.

## Background

[Problem 127](../0127-word-ladder/README.md) found the *length* of a shortest path with BFS. Listing *all*
shortest paths needs two phases, and separating them is the whole solution.

**Phase 1: BFS builds the shortest-path graph.** For every word, record all its **predecessors on shortest
paths**: the words exactly one layer earlier from which it can be reached. These edges form a directed acyclic
graph layered by distance from the start.

Two changes against the plain BFS make this correct:

- A word reached from several words **of the same layer** has several predecessors, and all must be recorded.
  So a word must not be marked visited the moment it is first generated. Process a whole layer, collect the next
  layer in a set, and remove that set from the unused words **after** the layer is finished.
- A word already reached in an **earlier** layer must not get new predecessors: such a path would not be
  shortest. The "unused" test guarantees it.

The search stops after the layer in which the end word appears.

**Phase 2: walk the graph backwards.** Starting from the end word, follow predecessor links to the begin word,
collecting paths by backtracking. Going **backwards** is essential for speed: every backward step lies on a
shortest path to the target by construction. A forward depth-first search from the begin word would wander into
the many branches that never reach the end word and is the usual cause of a time-out on this problem.

**Size of the output.** The number of shortest paths can be exponential in the path length; that part of the
cost is unavoidable. Everything else is the BFS of problem 127.

## Approaches

### 1. BFS records predecessors per layer, then paths are walked back from the end

**Complexity.** Phase 1 as in problem 127: O(N · L² · 26), since each of the 26·L candidates is a new word of length L to build and hash; phase 2 is proportional to the total length of the output.

<!-- code: bfs_layers_then_backtrack -->

## The general form

*All optimal solutions = a search that keeps every optimal predecessor + an enumeration over that record.*

- 126 Word Ladder II: BFS layers + backtracking.
- 140 Word Break II: a DP table of "can the suffix be broken" + backtracking guided by it.
- 1976 Number of Ways to Arrive at Destination, 1786: Dijkstra + counting over the shortest-path DAG.
- 113 Path Sum II, 797 All Paths From Source to Target: enumeration on a graph that is already a DAG.
- Reconstructing one optimal solution of any DP (72 edit script, 1143 LCS string): the same idea with a single
  predecessor per state.

## Edge cases

- The end word missing or unreachable: an empty list.
- Several predecessors in the same layer (the reason for the delayed "visited" marking).
- Longer routes to the end word must not be listed.
- The begin word may or may not be in the list.

## Related problems

- 127 Word Ladder, 140 Word Break II, 797 All Paths From Source to Target, 433 Minimum Genetic Mutation.
