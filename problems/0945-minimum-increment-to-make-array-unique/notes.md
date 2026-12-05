## The task

One move increments an element by 1. Return the minimum number of moves that make all elements distinct.

## Background

**Sort and push each element just above its predecessor.** In sorted order, give each element the smallest
value that is at least its own and larger than the value assigned to the previous element:

```text
value = max(x, previous value + 1);   moves += value − x
```

**Why this is optimal.** Elements can only grow. Processing in increasing order, the smallest element should
keep its value; each following element takes the smallest value still free at or above itself. An exchange
argument shows that giving a smaller free value to a larger element instead never reduces the total: the
final set of values is the same, only who takes which changes, and the total increase is
`Σ final − Σ original`.

**Counting variant.** Count occurrences per value. Sweeping values upwards, if a value has `c > 1` copies,
`c − 1` of them must move on to the next value (one move each); carry them into the next count. The total
number of carries is the answer. O(n + V), no sorting; the array needs room for `max + n` values.

**The pattern** "sort, then enforce a strictly increasing sequence with minimal raises" also solves 1647
(minimum deletions to make frequencies unique, pushing down), 2233-style problems, and 1846 (maximum element
after decrementing, capping instead of raising).

## Approaches

### 1. Sort; every element is raised to at least one more than the previous element

**Complexity.** O(n log n) time.

**Choose it when** asked this question.

<!-- code: sort_and_raise -->

### 2. Count each value; surplus copies of a value are carried to the next value, one move each

**Complexity.** O(n + V) time and space.

**Choose it when** the value range is small.

<!-- code: counting_with_carry -->

## The general form

*Make values distinct (or strictly ordered) at minimum cost: sort and adjust against the previous value.*

- 945 Minimum Increment to Make Array Unique (raise).
- 1647 Minimum Deletions to Make Character Frequencies Unique (lower).
- 1846 Maximum Element After Decreasing and Rearranging (cap at previous + 1).
- 1827 Minimum Operations to Make the Array Increasing (no sorting allowed: order fixed).
- 2971-style greedy on sorted values.

## Edge cases

- Already distinct (0).
- All equal (`0 + 1 + … + (n − 1)`).
- Duplicates that must jump over later values.
- Duplicates of the maximum (values beyond the original range).

## Related problems

- 1647, 1827, 1846, 442 Find All Duplicates in an Array.
