## The task

Design locks on a tree:

- `lock(num, user)`: lock the node if it is free;
- `unlock(num, user)`: unlock it if this user locked it;
- `upgrade(num, user)`: if the node and all its ancestors are free and at least one descendant is locked, unlock all
  descendants and lock the node.

## Background

**Remember who locked each node.** Lock and unlock only look at one node.

**Upgrade checks two directions.** Walk **up** through the parents to make sure nothing is locked. Walk **down** (a
DFS over the children) to find locked descendants; if there are none, change nothing and fail. Otherwise unlock
them and lock the node.

With at most 2,000 nodes and 2,000 calls, O(n) per upgrade is fine.

## Approaches

### 1. Store who locked each node; lock and unlock check one node; upgrade walks up to check no ancestor is locked and down to find and clear locked descendants

**Complexity.** O(1) for lock and unlock, O(n) for upgrade.

<!-- code: walk_up_and_down -->

## The general form

*Rules about ancestors and descendants: walk up the parent links, walk down the child lists.*

- 1993 Operations on Tree.
- 1483 Kth Ancestor of a Tree Node.

## Edge cases

- Unlocking with the wrong user.
- Upgrading with no locked descendant.

## Related problems

- 1483.
