## The task

Each pair `[x, y]` says: in the tree, one of `x` and `y` is an ancestor of the other. Pairs not listed must
**not** be ancestor-related. Count the rooted trees that match exactly: return 0, 1, or 2 (meaning "more than
one").

## Background

**Think of each node's "relatives"**: the nodes it shares a pair with (its ancestors and descendants).

**The root is related to everyone.** So some node must have `n − 1` relatives; otherwise there is no tree.

**A node's parent has at least as many relatives.** The parent is related to all of the child's relatives
(the child's ancestors are the parent's too, and so are the child's descendants), plus the child itself. So the
parent is the **closest** relative with at least as many relatives: the one with the smallest such count.

**Checking.** For each node (most relatives first), pick that parent and confirm that every relative of the
node is also a relative of the parent. If not, no tree exists.

**When are there two trees?** If a node and its parent have exactly the same number of relatives, they have
exactly the same relatives, so they could swap places. Then the answer is 2.

## Approaches

### 1. The root is linked to everyone; every other node's parent is its neighbour with the smallest degree that is at least its own; check each node's neighbours are inside its parent's; an equal degree means parent and child could swap (2 ways)

**Complexity.** About O(n · m) set lookups.

<!-- code: degree_parents -->

## The general form

*Rebuild a tree from "ancestor-related" facts: more relatives means higher up; the parent is the closest node
above.*

- 1719 Number Of Ways To Reconstruct A Tree.
- 1483 Kth Ancestor of a Tree Node.

## Edge cases

- No node related to everyone (0).
- A chain where neighbours could swap (2).
- A star (1).

## Related problems

- 1483.
