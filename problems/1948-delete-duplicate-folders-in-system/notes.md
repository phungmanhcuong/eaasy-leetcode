## The task

A file system is given as a list of folder paths. Two folders are *identical* if they contain the same set of
subfolders with the same structure all the way down (their own names may differ). Every folder that has an
identical twin is deleted, together with everything inside it. Return the remaining paths (any order).

## Background

**Build a tree (trie) of the folders.**

**Describe each folder's contents as text.** A folder's *signature* lists its children by name, each followed by
the child's own signature in brackets, with children sorted by name. Two folders are identical exactly when their
signatures are equal. Empty folders have an empty signature and are not counted as duplicates.

**Count the signatures**, then walk the tree again and skip every folder whose signature appears at least twice
(and everything below it). Collect the paths that remain.

**Related:** 652 (find duplicate subtrees: the same "serialise and count" idea).

## Approaches

### 1. Build a trie of the folders; describe each folder by a text listing its children and their descriptions (sorted); folders whose non-empty description appears twice or more are deleted with everything inside

**Complexity.** About O(total path length · log) to build and compare signatures.

<!-- code: trie_signatures -->

## The general form

*Find identical subtrees: give each subtree a canonical text (or id), then count.*

- 1948 Delete Duplicate Folders in System.
- 652 Find Duplicate Subtrees.

## Edge cases

- Duplicates inside a folder that is itself deleted.
- Empty folders (never duplicates).

## Related problems

- 652.
