## The task

For each query `q`, return the index of the `q`-th copy of `x` in `nums`, or −1 if there are fewer than `q` copies.

## Background

**List the positions of `x` once.** Then each query is a lookup.

## Approaches

### 1. List the positions of x in order; the q-th one is the answer for query q, or -1 if there are not that many

**Complexity.** O(n + q).

<!-- code: list_positions -->

## The general form

*Many questions about one value: precompute its positions.*

- 3159 Find Occurrences of an Element in an Array.
- 2089 Find Target Indices After Sorting Array.

## Edge cases

- `x` does not appear (all −1).

## Related problems

- 2089.
