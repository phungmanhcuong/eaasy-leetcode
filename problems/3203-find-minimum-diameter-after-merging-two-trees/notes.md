## The task

Join two trees with one new edge (between any node of the first and any node of the second). Return the smallest possible diameter (longest
path) of the joined tree.

## Background

**Join at the centres.** The new longest path is either an old longest path, or a path that crosses the new edge. A crossing path is shortest
when the edge joins the two centres. From a centre, the farthest node is `ceil(diameter / 2)` away. So the answer is

```text
max(d1, d2, ceil(d1/2) + ceil(d2/2) + 1)
```

**Finding a diameter.** BFS from any node to its farthest node; BFS again from there. The second distance is the diameter.

## Approaches

### 1. Join the two trees at their centres; the new longest path is the bigger old diameter, or half of each diameter (rounded up) plus the new edge

**Complexity.** O(n + m).

<!-- code: join_centres -->

## The general form

*Tree diameter: two BFS passes; the centre is halfway along it.*

- 3203 Find Minimum Diameter After Merging Two Trees.
- 1245 Tree Diameter.

## Edge cases

- Single-node trees (answer 1).

## Related problems

- 1245.
