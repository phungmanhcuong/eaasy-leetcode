## The task

`n` items; item `i` belongs to group `group[i]` or to no group (−1). Produce an ordering in which

- items of the same group are **adjacent** (each group forms one block), and
- every item comes after all the items in `beforeItems[i]`.

Return any such ordering, or an empty list if none exists.

## Background

**Two levels of ordering.** The block constraint means the final list is a sequence of groups, each
expanded into its items. So two orders are needed: an order of the **groups**, and an order of the
**items inside each group**.

**Step 0: make every item belong to a group.** Give each ungrouped item a fresh group id of its own; a
singleton block is no constraint. This removes the special case.

**Step 1: the group graph.** A dependency `b → i` with `group(b) ≠ group(i)` forces the whole block of
`b`'s group before the block of `i`'s group: an edge between groups. Topologically sort the groups; a cycle
means no valid block order exists.

**Step 2: the item graph.** Topologically sort the items with all dependencies; a cycle means failure.
Restricting this order to the items of one group gives a valid internal order of that group.

**Step 3: assemble.** Walk the groups in group order, emitting each group's items in the item order.

**Why this is correct.** Dependencies inside a group are respected by the item order; dependencies across
groups are respected by the group order; blocks are contiguous by construction. Conversely, a valid answer
induces acyclic orders on both graphs, so failure of either sort is a proof of impossibility.

**Kahn's algorithm** (repeatedly remove a node of in-degree 0) performs each sort and detects cycles by
counting the emitted nodes.

**Checking.** Many orders are valid: the tests verify the permutation, the dependencies and the
contiguity of every group.

## Approaches

### 1. Give every ungrouped item its own group; sort the groups topologically, sort the items topologically, and list each group's items in item order

**Complexity.** O(n + m + number of dependencies) time and space.

<!-- code: two_topological_sorts -->

## The general form

*Ordering with precedence constraints: topological sort; hierarchical constraints: one sort per level.*

- 1203 Sort Items by Groups Respecting Dependencies (groups and items).
- 210 Course Schedule II, 207 Course Schedule.
- 2392 Build a Matrix With Conditions (independent row and column orders).
- 269 Alien Dictionary, 310 Minimum Height Trees.
- 1136 Parallel Courses.

## Edge cases

- A cycle among items of one group.
- A cycle between groups even though the items are acyclic.
- Items without a group between grouped items.
- Groups with no items.

## Related problems

- 210 Course Schedule II, 2392, 269.
