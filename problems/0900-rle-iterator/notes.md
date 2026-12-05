## The task

A sequence is given in run-length encoding: `encoding[2i]` copies of the value `encoding[2i + 1]`. Implement
`next(n)`: consume the next `n` elements and return the **last** one consumed, or −1 if fewer than `n`
elements remain (the sequence is then exhausted).

## Background

**Never expand.** Counts go up to 10⁹: the decoded sequence cannot be stored. The iterator's state is just a
position **in the encoding**: which run is current, and how much of it is left.

**Consuming `n` elements.**

```text
while the current run has fewer than n elements left:   n −= what is left;  move to the next run
if no run is left: return −1
otherwise: take n from the current run; its value is the answer
```

Storing the remaining count directly in the encoding array (decrementing in place) means no second variable
is needed. A run that is used up exactly stays current with a count of 0 and is skipped by the next call (the
loop condition `count < n` with `n ≥ 1`).

**Amortised cost.** A call may skip many runs, but each run is skipped once in the iterator's lifetime: the
total work is O(number of runs + number of calls).

**After exhaustion** every further call returns −1: the index stays past the end.

**Iterators over compressed or lazy data** keep a cursor and advance it on demand: 284 (peeking iterator), 341
(flatten nested list), 173 (BST iterator), 604 (compressed string iterator), 1286 (combinations). The rule of
thumb: *the state should be proportional to the compressed size, not the logical size.*

## Approaches

### 1. Keep an index into the encoding and consume counts in place, never expanding the sequence

**Complexity.** Amortised O(1) per call; O(1) extra memory.

<!-- code: pointer_and_remaining -->

## The general form

*Iterate over a compactly described sequence without materialising it:*

- 900 RLE Iterator.
- 604 Design Compressed String Iterator.
- 341 Flatten Nested List Iterator, 251 Flatten 2D Vector.
- 173 Binary Search Tree Iterator, 284 Peeking Iterator.
- 880 Decoded String at Index (random access instead of iteration).

## Edge cases

- A call that crosses several runs.
- A call that ends exactly at the end of a run.
- Runs with a count of 0.
- Requests beyond the end (−1 now and afterwards).
- Counts up to 10⁹.

## Related problems

- 604 Design Compressed String Iterator, 341, 443 String Compression, 880.
