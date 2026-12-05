## The task

Each `*` deletes itself and the smallest letter to its left (if there are several, you may choose which). Return the alphabetically smallest
result.

## Background

**Which copy to delete?** When several copies of the smallest letter are to the left, deleting the **rightmost** one is best: it keeps the
small letters early in the string.

**A heap of the remaining letters,** ordered by letter and then by position from the right. Each `*` removes the top. At the end, keep every
letter that was never deleted.

## Approaches

### 1. Walk the string; keep a min-heap of the letters not yet deleted, ordered by letter and then by later position first; each '*' deletes the top of the heap; finally keep the letters that were never deleted

**Complexity.** O(n log n).

<!-- code: heap_of_letters -->

## The general form

*"Delete the smallest so far" many times: a heap; break ties to keep the result small.*

- 3170 Lexicographically Minimum String After Removing Stars.
- 2390 Removing Stars From a String.

## Edge cases

- No stars (unchanged).

## Related problems

- 2390.
