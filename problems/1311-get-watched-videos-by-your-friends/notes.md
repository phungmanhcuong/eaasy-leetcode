## The task

People are connected as friends. "Level 1" friends are your direct friends; "level k" friends are people
whose **shortest** friendship chain to you has exactly `k` steps. Collect the videos watched by your level-k
friends, and return them sorted by how many of those friends watched them (fewest first), then
alphabetically.

## Background

**Shortest distance in an unweighted graph: BFS.** Expand from yourself one ring at a time, never revisiting
anyone. After `level` rings, the current ring holds exactly the people at that distance. Someone reachable
in fewer steps was already seen and is not included again.

**Then count and sort.** Count each video over the people in that ring, and sort by `(count, name)`.

**Related:** 1162 (distance from many sources), 841, 127 (word ladder: distances).

## Approaches

### 1. BFS from you to find the friends at exactly the given level; count their videos and sort by (count, name)

**Complexity.** O(n + friendships + V log V) for V different videos.

<!-- code: bfs_level_then_sort -->

## The general form

*People at an exact distance: BFS ring by ring.*

- 1311 Get Watched Videos by Your Friends.
- 863 All Nodes Distance K in Binary Tree.
- 127 Word Ladder.

## Edge cases

- A person reachable both at distance 1 and 2 (counts only at 1).
- A level beyond everyone (empty).
- Ties in count (alphabetical).

## Related problems

- 863, 127.
