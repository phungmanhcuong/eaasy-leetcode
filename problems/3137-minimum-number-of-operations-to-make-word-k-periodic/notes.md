## The task

One operation copies one block of length `k` (starting at a multiple of `k`) over another such block. Return the fewest operations to make
the word repeat one block over and over.

## Background

**Keep the most common block.** Every block that differs from the final block needs one copy. So choose the block that already appears
most often.

## Approaches

### 1. Cut the word into blocks of length k; keep the most common block and replace every other block with it

**Complexity.** O(n).

<!-- code: most_common_block -->

## The general form

*"Make all equal by copying": keep the most common one, change the rest.*

- 3137 Minimum Number of Operations to Make Word K-Periodic.
- 1007 Minimum Domino Rotations For Equal Row.

## Edge cases

- Already periodic (0).

## Related problems

- 1007.
