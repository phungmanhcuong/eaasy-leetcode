## The task

Return every path from the root to a leaf whose values add up to a given target, each as the list of its node
values.

## Background

Problem 112 asked *whether* such a path exists; this one wants the paths. Two things change.

**The path itself must be carried.** Besides the remaining sum, the walk needs the list of values from the root
to the current node. Two ways to keep it:

1. **One shared list, with push on entry and pop on exit.** This is backtracking on a tree: "step onto the node,
   explore, step back". Memory O(h). Because the list is shared and keeps changing, each found path must be
   **copied** when recorded; storing the list itself would leave the result full of references to one (finally
   empty) list.
2. **A separate list per branch** (`path + [value]`). No undo and no copy at the leaf, but every step copies the
   path so far: O(h) work per node.

**The walk does not stop at the first hit.** With `or` in problem 112 the search ended as soon as one path was
found. Here both subtrees are always explored.

**Where the pop goes.** The pop must run on every way out of the function. Returning early after recording a
leaf, before the pop, leaves the leaf's value on the shared path and corrupts every later path. Writing the
function with a single exit (record, recurse left, recurse right, pop) avoids that.

## Approaches

### 1. Depth-first with one shared path, copied at the leaves

**Complexity.** Every node is visited once; copying a found path costs O(h). In the worst case (many leaves, all
matching) that is O(n · h), up to O(n²) for degenerate shapes. Extra space O(h).

**Choose it when** asked this question.

<!-- code: backtracking -->

### 2. Loop with a stack of (node, remaining sum, path)

Each stack entry carries its own copy of the path.

**Complexity.** O(n · h) time and memory.

**Choose it when** recursion is unwanted; the per-entry path trades memory for the absence of any undo step.

<!-- code: iterative -->

## The general form

See the root-to-leaf table in [problem 112](../0112-path-sum/README.md). The "shared path + copy at the leaf"
mechanism is the same one used for subsets (78), combinations (77) and permutations (46): a tree walk where the
tree is given instead of implied by choices.

## Edge cases

- Empty tree; no matching path.
- Equal values on different branches: the same list of values may appear twice, once per path.
- The sum reached at an inner node (not a path).
- Negative values and zeros.

## Related problems

- 112 Path Sum, 437 Path Sum III, 257 Binary Tree Paths, 129 Sum Root to Leaf Numbers.
