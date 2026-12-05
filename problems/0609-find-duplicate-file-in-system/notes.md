## The task

Each input string describes a directory and its files: `"dir/path name1(content1) name2(content2) …"`. Return
the groups of files (as full paths `dir/path/name`) that have **identical content**; only groups of at least
two files.

## Background

**Group by a key.** The whole problem is the pattern of problem 49 (Group Anagrams): put every item into a hash
map under a **key that is equal exactly for items that belong together**, then read off the groups. Here the
key is the file content itself and the item is the full path.

**Parsing.** Split an entry on spaces: the first token is the directory, each further token is
`name(content)`. Split that at the first `(`, and drop the final `)`. File names and contents contain no
spaces, which is what makes the simple split valid; with arbitrary content a proper tokenizer would be needed.

**Output filter.** Only content shared by two or more files is a duplicate: skip groups of size 1.

**The follow-up questions are the real content of this problem** (a system-design discussion in disguise):

- *Real file systems:* walk the directory tree with **DFS or BFS**. BFS explores level by level and benefits
  from locality of neighbouring directories; DFS needs memory proportional to the depth only.
- *Very large files (GBs):* do not use the content as a key. Compare cheaply first and expensively last:
  **group by file size**, then by a **hash of the first block** (say 1 KB), then by a **hash of the whole file**
  (MD5 / SHA-256), and finally, if false positives are unacceptable, **byte by byte**. Each stage only looks at
  files that the previous stage could not separate.
- *Reading only 1 KB at a time:* the hashes are computed incrementally (streaming), so memory stays constant.
- *Cost:* the bottleneck is disk I/O; the staged filter minimises the bytes read. Hashing all files fully is
  O(total size); the comparison stages reduce it drastically when most files differ in size.
- *False positives:* equal hashes do not prove equal content; the final byte comparison does.

## Approaches

### 1. Parse every entry and group the full paths by file content

**Complexity.** O(total length of the input) time and space.

<!-- code: group_by_content -->

## The general form

See [problem 49](../0049-group-anagrams/README.md): *group items by a canonical key in a hash map.*

| Problem | Key |
|---|---|
| 49 Group Anagrams | sorted letters or letter counts |
| 609 Find Duplicate File in System | file content (in practice: size, then hashes) |
| 249 Group Shifted Strings | differences between consecutive letters |
| 652 Find Duplicate Subtrees | serialisation of the subtree |
| 1282 Group the People Given the Group Size | the group size |
| 2352 Equal Row and Column Pairs | the row as a tuple |

## Edge cases

- No duplicates (an empty result).
- Duplicates inside one directory.
- The same file name in different directories (the path distinguishes them).
- Directories with a single file; contents that resemble names.

## Related problems

- 49 Group Anagrams, 652 Find Duplicate Subtrees, 249 Group Shifted Strings, 1948 Delete Duplicate Folders in
  System.
