## The task

Duplicate every zero of a fixed-length array **in place**, shifting the remaining elements to the right;
elements pushed beyond the end are lost. Nothing is returned.

## Background

**Why forwards fails.** Writing the duplicated zero immediately overwrites the next element before it has
been read.

**Shift from the back.** The final position of every element is known in advance: element `i` goes to
`i + (number of zeros before i)`. Processing from the **right**, each write lands at or to the right of the
read position, so unread data is never destroyed:

1. count the zeros: the fully expanded array would have length `n + zeros`;
2. walk `read` from `n − 1` down to 0 with a `write` pointer into the *imaginary* expanded array; perform a
   write only if `write < n`; a zero is written twice.

Using positions of the imaginary array avoids the fiddly question "does the last zero get duplicated or is
its copy cut off?": each copy is simply written or not according to its own index.

**The buffer version** builds the expanded prefix in a new array and copies it back: O(n) extra space, the
natural first answer and a reference for testing.

**In-place shifting from the far end** is the same idea as 88 (merge sorted array from the back), URL-ifying
a string (replace spaces by `%20`), 283 (move zeroes, forwards because data only moves left).

## Approaches

### 1. Count the zeros, then copy from the back to the positions the elements take after the shift

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** asked this question.

<!-- code: backward_write -->

### 2. Build the result in a separate buffer and copy it back

**Complexity.** O(n) time and space.

<!-- code: copy_buffer -->

## The general form

*In-place expansion or compaction: move data in the direction that never overwrites unread elements.*

- 1089 Duplicate Zeros (expansion: from the back).
- 88 Merge Sorted Array (from the back).
- 283 Move Zeroes, 27 Remove Element, 26 Remove Duplicates (compaction: from the front).
- 443 String Compression.

## Edge cases

- No zeros (unchanged).
- A zero in the last position (its duplicate falls off).
- A zero whose duplicate lands exactly on the last cell.
- All zeros.

## Related problems

- 88 Merge Sorted Array, 283 Move Zeroes, 27.
