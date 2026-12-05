## The task

An array may contain duplicates. Implement `pick(target)`: return, uniformly at random, one of the indices `i`
with `nums[i] == target` (the target is guaranteed to occur).

## Background

Two designs with opposite costs: the same trade-off as in problem 382.

**Preprocess: a map from value to its list of indices.** Built once in O(n) time and memory. A pick is then a
random element of one list: O(1). Best when `pick` is called often and the memory is available.

**No preprocessing: reservoir sampling.** Scan the array; among the positions that hold the target, keep one
candidate, replacing it at the `k`-th matching position with probability `1/k`. As shown in
[problem 382](../0382-linked-list-random-node/README.md), every matching position ends up chosen with
probability `1/m` when there are `m` of them, and `m` need not be known. O(n) per pick, O(1) extra memory.

The reservoir version is what the problem was designed for (the original statement stressed that the array is
very large and extra space is expensive); it also works when the data is a stream that can be replayed but not
stored with an index.

**Filtering inside the reservoir.** The only change from problem 382 is that the counter advances only for
elements that pass the filter (`== target`). Sampling uniformly from "the items of a stream that satisfy a
predicate" is this same loop with any predicate.

## Approaches

### 1. Map each value to the list of its indices; pick a random entry

**Complexity.** O(n) to build, O(1) per pick, O(n) memory.

**Choose it when** there are many picks.

<!-- code: index_lists -->

### 2. Reservoir sampling over the positions that hold the target

**Complexity.** O(n) per pick, O(1) extra memory.

**Choose it when** memory is the constraint, or the data is a stream.

<!-- code: reservoir_sampling -->

## The general form

See [problem 382](../0382-linked-list-random-node/README.md) (reservoir sampling) and
[problem 380](../0380-insert-delete-getrandom-o1/README.md) (structures built for random access). Random
selection problems by what is known in advance:

| Known | Tool |
|---|---|
| all candidates, random access | random index (380, 398 with lists) |
| candidates arrive one by one, count unknown | reservoir sampling (382, 398) |
| weights | prefix sums + binary search (528, 497) |
| a set of forbidden items | remap to a dense range (710) |

## Edge cases

- The target occurs once (always that index).
- The target's copies are at the ends or interleaved with other values.
- Several different targets on the same object.

## Related problems

- 382 Linked List Random Node, 528 Random Pick with Weight, 380 Insert Delete GetRandom O(1), 710.
