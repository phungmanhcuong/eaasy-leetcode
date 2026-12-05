## The task

Given a list of folder paths (`/a/b/c` style, all distinct), remove every folder that is a **sub-folder**
of another folder in the list. Return the rest in any order.

## Background

**Sub-folder means "prefix followed by a slash".** `/a/b` is inside `/a` because it starts with `/a/`.
A bare string-prefix test is wrong: `/a/bc` starts with `/a/b` but is a sibling, not a child. Always append
the separator before testing.

**Method 1: sort.** In lexicographic order, all paths that start with `X/` form one contiguous block, and
the folder `X` itself comes before that block. (Other names such as `Xa` may sort between `X` and the block
or after it; they are not descendants and are kept.) Scan the sorted list keeping the **last kept** folder;
a path is dropped iff it starts with `last + "/"`, and otherwise becomes the new `last`.

It suffices to compare with the last kept folder: if a path is inside any kept folder, that folder is the
most recent one kept (everything between them is inside it too).

**Method 2: look up the ancestors.** Put all paths in a hash set; for each path, test each of its proper
ancestor paths (cut at every slash). No sorting; cost proportional to the depth of each path.

**Method 3: a trie of components.** Insert the paths by components, marking ends; a path is a sub-folder
iff the insertion or a later walk passes through a marked node. The natural structure when the folder
tree itself is needed afterwards (588, 1166).

## Approaches

### 1. Sort the paths; a folder is a sub-folder iff it starts with the last kept folder followed by a slash

**Complexity.** O(n log n) comparisons of strings of length up to L.

**Choose it when** asked this question.

<!-- code: sort_and_compare_with_last_kept -->

### 2. Put all folders in a set; a folder is removed if one of its proper parent paths is in the set

**Complexity.** O(n · L²) character work in the worst case (L = path length), no sorting.

<!-- code: check_every_parent -->

## The general form

*Hierarchical paths: prefix relations decided at component boundaries (sort, hash the ancestors, or a
trie).*

- 1233 Remove Sub-Folders from the Filesystem.
- 1166 Design File System, 588 Design In-Memory File System.
- 71 Simplify Path, 388 Longest Absolute File Path.
- 208 Implement Trie, 14 Longest Common Prefix.

## Edge cases

- A name that extends another name (`/ab` and `/abc`): not nested.
- A parent listed after its child.
- Several levels of nesting (only the top one stays).

## Related problems

- 1166, 208 Implement Trie, 71 Simplify Path.
