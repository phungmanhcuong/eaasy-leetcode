## The task

Pick a root so that every node has at most two children, and all nodes at the same depth share a colour that steps R → B → W → R … with depth. Return
any such root, or −1.

## Background

**Every edge points one way.** A parent and its child are one depth apart, so the child's colour must be the next colour after the parent's. For an edge
with colours `x` and `y`, either `y` comes after `x` (the `x` end is the parent) or `x` comes after `y` (the `y` end is the parent). Equal colours fit
neither way, and that means no root works.

**The root is then forced.** With every edge pointing from parent to child, the root is the only node with no edge pointing into it, and every other
node needs exactly one (one parent). When that holds, depths follow the edges, so the colour pattern holds automatically.

**At most two children.** Every node has degree at most 3, so a non-root node (one edge goes to its parent) has at most 2 children. Only the root
needs a check: degree at most 2.

## Approaches

### 1. Along every edge the colour must step forward (R to B to W to R) going away from the root, so each edge points one fixed way, or the answer is -1 if its ends do not fit; the root must be the only node with no edge pointing into it, every other node needs exactly one, and the root may have at most two children

**Complexity.** O(n).

<!-- code: direction_from_colours -->

## The general form

*Rules that fix each edge's direction: orient every edge, then the root is the one node nothing points to.*

- 4085 Find Root of a Colored Tree.
- 1557 Minimum Number of Vertices to Reach All Nodes.

## Edge cases

- An edge whose ends have the same colour (−1).
- A root with three neighbours (−1).

## Related problems

- 1557.
