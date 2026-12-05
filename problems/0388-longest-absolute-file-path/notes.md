## The task

A file system is written as one string: each entry on its own line (`\n`), with one tab (`\t`) per level of
nesting; names containing a dot are files, the others directories. Return the length of the longest **absolute
path to a file** (components joined by `/`), or 0 if there is no file.

## Background

**The text is a preorder listing of a tree.** Indentation gives the depth of each entry, and an entry's parent
is the most recent entry with depth one less. While reading such a listing top to bottom, the entries "currently
open" form the path from the root to the present line: a **stack** indexed by depth.

**Only lengths are needed.** Instead of the names, keep for each depth the **length of the path prefix**:

```text
lengthAt[d] = length of "ancestor₀/ancestor₁/…/ancestor_{d−1}/"       (lengthAt[0] = 0)
```

For a line at depth `d` with a name of length `L`:

- a **file**: its full path has length `lengthAt[d] + L`: a candidate for the answer;
- a **directory**: its children will be at depth `d + 1` and start after `name/`:
  `lengthAt[d + 1] = lengthAt[d] + L + 1`.

Writing `lengthAt[d + 1]` simply **overwrites** whatever an earlier, now closed, directory left there. No
explicit pops are needed: an array (or map) indexed by depth *is* the stack, because a new entry at depth `d`
implicitly discards everything deeper.

**Parsing details.**

- The depth is the number of leading tabs; `lastIndexOf('\t') + 1` gives it, since tabs occur only at the
  start of a line.
- Spaces are ordinary characters of a name (`"    file.txt"` is a file at the root whose name starts with four
  spaces).
- Only files count: a long chain of directories without a file contributes nothing.

## Approaches

### 1. Keep the path length at each depth; a line at depth d extends the length at depth d - 1

**Complexity.** O(n) time for the length of the input; O(depth) extra space.

<!-- code: length_per_depth -->

## The general form

*Process an indented or nested listing with a stack keyed by depth:*

- 388 Longest Absolute File Path (indentation by tabs).
- 71 Simplify Path (a stack of path components).
- 1028 Recover a Tree From Preorder Traversal (depth given by dashes).
- 394 Decode String, 726 Number of Atoms, 385 Mini Parser (depth given by brackets).
- 636 Exclusive Time of Functions (a call stack from a log).

## Edge cases

- No file at all.
- Files directly at the root.
- Returning to a shallower depth after a deeper directory.
- Names with spaces.

## Related problems

- 71 Simplify Path, 1028 Recover a Tree From Preorder Traversal, 394 Decode String, 636.
