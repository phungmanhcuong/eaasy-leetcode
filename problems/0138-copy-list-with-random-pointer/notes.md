## The task

Each node of a linked list has, besides `next`, a `random` pointer to any node of the list or to null. Build a
**deep copy**: a new list of new nodes whose `next` and `random` pointers reproduce the original's structure and
point only into the copy.

## Background

**Copying a structure with cross-references.** Copying values is trivial; the difficulty is the pointers. A
`random` pointer may lead to a node whose copy does **not exist yet** (it lies further down the list), or to a
node visited long ago. What is needed is a way to answer, for any original node, *"where is your copy?"*

**The general tool: a map from old to new.** Create all copies first and record `copyOf[original] = copy`. Then
set every pointer of every copy by translating the original's pointer through the map. Two passes, no ordering
problems. This is how any object graph is deep-copied (and what serialisation libraries do); problem 133 (clone a
graph) is the same map with a traversal instead of a list walk.

**The O(1)-memory trick: store the map in the list.** The map's only job is "original → copy". If each copy is
placed **right after its original**, that mapping is `node.next`:

```text
A → A' → B → B' → C → C'
```

Then `A'.random = A.random.next` (the node after the original's target is that target's copy). A third pass
unweaves the two lists and restores the original. The idea of temporarily using the structure itself as the
lookup table is the one behind Morris traversal (94) and the first-row markers of problem 73.

**What "deep" requires.** No node of the copy may be a node of the original, and every pointer of the copy must
point inside the copy. The tests check both, and that the original list is unchanged afterwards (the interleaving
approach modifies it on the way and must put it back).

## Approaches

### 1. Hash map from each original node to its copy

**Complexity.** O(n) time, O(n) extra space for the map.

**Choose it when** asked this question; it is the technique that generalises.

> [!NOTE]
> Java: `HashMap.get(null)` returns null, which is exactly the translation wanted for a null pointer. Python: the
> map is created with `{None: None}` for the same effect.

<!-- code: hash_map -->

### 2. Weave the copies into the list, set random pointers, unweave

**Complexity.** O(n) time, O(1) extra space (beyond the copy itself).

**Choose it when** the follow-up asks for constant extra memory. Keep the three passes separate: setting
`random` while unweaving in one pass breaks pointers that are still needed.

<!-- code: interleave -->

## The general form

*Deep-copy a linked structure: a map from original nodes to copies, filled by a traversal.*

- 138 Copy List with Random Pointer: the traversal is the `next` chain.
- 133 Clone Graph: DFS or BFS; the map doubles as the "visited" set.
- 1485 Clone Binary Tree With Random Pointer, 1490 Clone N-ary Tree: the same on trees.
- 297 Serialize and Deserialize Binary Tree: copy through a text form, references become indices.

## Edge cases

- Empty list.
- A random pointer to the node itself; to null; several nodes pointing to one node.
- Random pointers both forwards and backwards.
- Equal values in different nodes (identity, not value, defines the structure).

## Related problems

- 133 Clone Graph, 1485 Clone Binary Tree With Random Pointer, 21 Merge Two Sorted Lists, 328 Odd Even Linked
  List (the unweaving step).
