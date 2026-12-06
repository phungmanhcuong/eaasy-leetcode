## The task

`routes[i]` is the cycle of stops that bus `i` drives forever. Starting at stop `source` (not on a bus), return
the least number of **buses** needed to reach stop `target`, or −1.

## Background

**What is a "step"?** The cost is the number of buses boarded, not the number of stops passed. Riding one bus
reaches **every** stop of its route at the same cost. So in the graph that BFS should explore, one edge is
"take a bus", not "drive to the next stop".

**Model 1: stops and routes as two kinds of nodes.** From a stop, board any route serving it (cost 1); from a
route, get off at any of its stops (cost 0). BFS over stops, level by level:

- precompute `stop → routes through it`;
- when a stop is dequeued, expand each of its routes **once**: mark the route used, and enqueue all its
  unvisited stops with `buses + 1`.

Marking **routes** (not only stops) is what makes the search linear: without it, every stop of a popular route
would re-scan the whole route, O(L²) per route. Total work: each route's stop list is scanned once.

**Model 2: a graph of routes.** Two routes are adjacent if they share a stop. Start from all routes containing
the source (distance 1); the answer is the distance of the first route containing the target. Building the
graph compares all pairs of routes (set intersection): O(R²·L) for `R` routes: 500² pairs here.

**Special case.** `source == target` needs 0 buses even if no route serves the stop.

**The lesson.** *Choose the graph whose edges cost exactly one unit of what is being minimised.* Other
examples: 127 (words with wildcard intermediates), 1345 (jump to any index with the same value: expand each
value once, the same "use a group once" trick), 2493.

## Approaches

### 1. BFS over stops; boarding any unused route at a stop reaches all its stops with one more bus

**Complexity.** O(total number of stops on all routes) time and space.

**Choose it when** asked this question.

<!-- code: bfs_over_stops -->

### 2. Graph of routes (edges between routes sharing a stop); BFS from the routes through the source

**Complexity.** O(R²·L) to build the route graph, O(R²) for the search. Memory: O(R² + total stops), since each route's stops are stored too.

**Choose it when** the number of routes is small compared with the number of stops.

<!-- code: bfs_over_routes -->

## The general form

*BFS where one move reaches a whole group of nodes: expand each group once.*

- 815 Bus Routes (routes).
- 1345 Jump Game IV (indices holding the same value).
- 127 Word Ladder (words matching the same wildcard pattern).
- 1129 Shortest Path with Alternating Colors, 787 (other "what counts as a step" variations).
- 2608 Shortest Cycle in a Graph.

## Edge cases

- Source equals target (0).
- The target on no route, or in a different connected group of routes (−1).
- The source and the target on the same route (1).
- Routes with a single stop.

## Related problems

- 1345 Jump Game IV, 127 Word Ladder, 752 Open the Lock, 787.
