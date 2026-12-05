## The task

In an undirected graph, every node has at most 2 edges. Give the nodes the values 1 to `n` (each once) to make the sum over all edges of
`value(a) · value(b)` as large as possible.

## Background

**The shape of the graph.** With at most 2 edges per node, every connected part is a cycle or a path (a lone node is a path of 1).

**Inside one part: a zigzag.** Put the largest value in the middle, then the next ones on alternating sides going outward. Then every value sits
next to values close to its own size, which makes the products as big as possible. In a cycle, the two smallest values meet to close it.

**Which part gets which values.** Hand out the biggest values first to cycles (they have one more edge than a path of the same size), then to
paths, larger parts first. Each part gets a block of consecutive values.

## Approaches

### 1. Every node has at most 2 edges, so the graph is a set of cycles and paths; hand out the largest values to cycles first, then to paths, bigger parts first; inside a part, place values in a zigzag (largest in the middle, the next ones on alternating sides) so big values sit next to big values

**Complexity.** O(n log n).

<!-- code: zigzag_values -->

## The general form

*Maximise a sum of neighbour products: put big values next to big values (zigzag order), and give the parts with more edges the biggest values.*

- 3547 Maximum Sum of Edge Values in a Graph.
- 2285 Maximum Total Importance of Roads.

## Edge cases

- No edges (0).
- Several cycles of different sizes.

## Related problems

- 2285.
