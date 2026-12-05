## The task

Replace every node's value with the sum of its cousins' values. Cousins are nodes on the same level with a different
parent.

## Background

**Cousins = the whole level minus the family.** For a child of `v`, its cousins are everyone on its level except `v`'s own
children. So work from each parent: compute the next level's total, and give each of `v`'s children
`total − (sum of v's children)`.

Doing it from the parent is important: by the time we change a level, we still need the old values of that level, and the
parent's view gives them before they are overwritten.

## Approaches

### 1. A node's cousins are everyone on its level except itself and its sibling; go level by level: each node gets (sum of the next level) minus (sum of its own children) written into those children

**Complexity.** O(n).

<!-- code: level_minus_family -->

## The general form

*"Everyone on my level except my family": level total minus the family total.*

- 2641 Cousins in Binary Tree II.
- 993 Cousins in Binary Tree.

## Edge cases

- The root (0).
- An only child.

## Related problems

- 993.
