## The task

The array lists pairs `[count, value]`. Decode it: write each `value` `count` times, in order.

## Background

**Run-length encoding** stores a run of equal values as "how many" and "which value". Decoding just expands
each pair. Read the array two entries at a time.

**Related:** 443 (string compression: the encoding side), 900 (RLE iterator: decode lazily), 1309.

## Approaches

### 1. Read the array two numbers at a time: (count, value), and write value count times

**Complexity.** O(size of the output).

<!-- code: expand_pairs -->

## The general form

*Run-length encoding and decoding.*

- 1313 Decompress Run-Length Encoded List.
- 443 String Compression.
- 900 RLE Iterator.

## Edge cases

- One pair.
- The same value in two pairs.

## Related problems

- 443, 900.
