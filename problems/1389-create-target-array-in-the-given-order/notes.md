## The task

Start with an empty list. For each `i`, insert `nums[i]` at position `index[i]` (shifting later elements to
the right). Return the final list.

## Background

**Just do what it says.** List insertion shifts the later elements; with at most 100 elements, the O(n²)
cost does not matter.

**For large inputs** this would need a structure that inserts in O(log n) (a balanced tree or a Fenwick tree
working backwards), as in 406 (queue reconstruction by height).

## Approaches

### 1. Insert each value at its index into a growing list

**Complexity.** O(n²) time.

<!-- code: insert_in_order -->

## The general form

*Simulate insertions at positions.*

- 1389 Create Target Array in the Given Order.
- 406 Queue Reconstruction by Height.

## Edge cases

- Inserting at the front every time.
- Inserting at the end every time.

## Related problems

- 406.
