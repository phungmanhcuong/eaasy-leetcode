## The task

Decide whether the tree `subRoot` is a **subtree** of `root`: some node of `root`, together with **all of its
descendants**, is identical to `subRoot` in structure and values.

## Background

**Two different recursions.** The solution composes

- `same(a, b)`: are two trees identical? (problem 100: both empty, or equal root values and identical children
  pairwise);
- `isSubtree(root, sub)`: does `same` succeed **at some node** of `root`? Try the current node, else recurse
  into both children.

Keeping these as two functions matters. A single recursion that "continues matching wherever values agree"
confuses "match starts here" with "match continues here" and gives wrong answers.

**A subtree includes everything below.** Matching must go all the way down to the null children on both sides:
a node of `root` whose upper part looks like `subRoot` but which has extra descendants does not count (example
2). `same` enforces this because it compares the nulls too.

**Cost.** In the worst case `same` runs at every node of `root`: O(m·n) for trees of `m` and `n` nodes (the
limits, 2000 and 1000, make this fine).

**Linear time: serialise, then substring search.** Problem 297 showed that a preorder traversal **with null
markers** determines a tree uniquely. Then `subRoot` is a subtree of `root` exactly when its serialisation occurs
as a contiguous piece of `root`'s serialisation. Two cautions:

- every value needs a **leading delimiter**, otherwise `"12"` contains `"2"`;
- the null markers are essential, otherwise different shapes produce equal strings.

With a linear-time string search (KMP, problem 28) this is O(m + n). A further alternative hashes every subtree
bottom-up (a Merkle-style hash) and compares hashes; problem 652 uses that idea to find duplicate subtrees.

## Approaches

### 1. At every node of the big tree, test whether the two trees are identical from there

**Complexity.** O(m·n) time in the worst case, O(h) recursion.

**Choose it when** asked this question.

<!-- code: compare_at_every_node -->

### 2. Serialise both trees with null markers and search one string in the other

**Complexity.** O(m + n) to serialise; the search is linear with KMP (library searches are fast in practice).

**Choose it when** a linear bound is requested.

<!-- code: serialize_and_search -->

## The general form

*Compare tree shapes:*

| Problem | Question | Tool |
|---|---|---|
| 100 Same Tree | identical? | simultaneous recursion |
| 101 Symmetric Tree | mirror images? | the same with sides swapped |
| 572 Subtree of Another Tree | identical to some whole subtree? | same() at every node, or serialise + search |
| 1367 Linked List in Binary Tree | a downward path equals a list? | "starts here" versus "continues here" |
| 652 Find Duplicate Subtrees | which subtrees repeat? | serialisation or id per subtree in a hash map |
| 951 Flip Equivalent Binary Trees | equal up to swapping children? | recursion trying both pairings |

## Edge cases

- `subRoot` equal to the whole tree, or to a single leaf.
- Same values with a different shape (a child on the other side).
- A candidate node with extra descendants.
- Repeated values (several candidate nodes).
- Multi-digit values in the serialised form.

## Related problems

- 100 Same Tree, 652 Find Duplicate Subtrees, 297 Serialize and Deserialize Binary Tree, 1367.
