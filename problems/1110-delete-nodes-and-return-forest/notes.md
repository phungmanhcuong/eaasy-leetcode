## The task

Delete the nodes whose values are listed (values are unique). The remaining nodes form a **forest**; return
the roots of its trees, in any order.

## Background

**Who becomes a root?** A surviving node is the root of a tree exactly when it has **no surviving parent**:

- the original root, if it is not deleted;
- every non-deleted child of a deleted node.

**What must be cut?** The link from a surviving parent to a deleted child, and (to be tidy) the links out
of a deleted node.

**One traversal with a set.** Put the values to delete in a hash set. Visit every node together with the
knowledge of whether it is deleted; handle its children as above. The recursive formulation passes a flag
`is_root` down and returns the (possibly null) node to the parent:

```text
process(node, is_root):
    deleted = node.val in doomed
    if is_root and not deleted: add node to the forest
    node.left  = process(node.left,  deleted)
    node.right = process(node.right, deleted)
    return null if deleted else node
```

"A child is a root iff its parent was deleted" is the whole algorithm; the iterative version in the code
does the same with an explicit stack (the tree may be a chain of 1,000 nodes).

**Read the children before cutting.** Save `left` and `right` before nulling the links, or the traversal
loses the subtrees.

**Tree-deletion relatives.** 450 (delete a node in a BST), 814 / 1325 / 1080 (prune by a condition, each
call returning the surviving subtree), 2096.

## Approaches

### 1. Traverse with the parent at hand: a deleted node is cut from its parent, and each surviving child of a deleted node (and the root, if it survives) starts a new tree

**Complexity.** O(n) time and space.

<!-- code: traverse_with_parent -->

## The general form

See [problem 1080](../1080-insufficient-nodes-in-root-to-leaf-paths/README.md): removing nodes from a
tree.

- 1110 Delete Nodes And Return Forest.
- 814 Binary Tree Pruning, 1325 Delete Leaves With a Given Value.
- 450 Delete Node in a BST.
- 2385-style conversions of a tree into a graph after cutting.

## Edge cases

- The root is deleted (its children become roots).
- A deleted node whose child is also deleted (grandchildren become roots).
- Everything deleted (empty forest).
- Values to delete that are not in the tree.

## Related problems

- 814, 1325, 450 Delete Node in a BST.
