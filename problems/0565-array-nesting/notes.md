## The task

`nums` is a permutation of `0 … n − 1`. Starting from an index `k`, build the set
`{nums[k], nums[nums[k]], nums[nums[nums[k]]], …}` until a value would repeat. Return the size of the largest
such set over all starting indices.

## Background

**A permutation is a set of disjoint cycles.** The map `i → nums[i]` sends every index to exactly one index, and
every index is the image of exactly one index. Following the arrows from any start therefore **returns to the
start** without ever merging into another path: the functional graph consists of separate cycles, with no tails
(compare problem 287 or 457, where the function is not a bijection and tails exist).

The set built from `k` is the cycle containing `k`, and its size is the cycle's length. So the answer is the
**length of the longest cycle**.

**Every start on the same cycle gives the same set.** Once a cycle has been walked, none of its indices needs to
be tried again: mark them visited. Each index is then processed once: **O(n)** in total, although a naive
"walk from every start" would be O(n²) on a single long cycle.

**Marking.** A boolean array, or, if the input may be modified, overwrite visited cells with a sentinel (−1):
O(1) extra memory. The index-as-key tricks of problems 41, 442 and 448 apply because the values are exactly the
index range.

**Cycle decomposition** is a recurring tool: the minimum number of swaps to sort a permutation is
`n − (number of cycles)` (problems 765, 2471); rotating an array in place walks its cycles (189, juggling
method); 1529 / 2360 look for the longest cycle in more general graphs.

## Approaches

### 1. Follow each cycle of the permutation once, marking visited indices

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: follow_cycles -->

### 2. The same, marking visited cells inside the array

**Complexity.** O(n) time, O(1) extra space when the input may be overwritten.

**Choose it when** memory is the concern.

<!-- code: mark_in_place -->

## The general form

See the functional-graph list in [problem 457](../0457-circular-array-loop/README.md). Cycles of a
permutation:

- 565 Array Nesting (longest cycle).
- 765 Couples Holding Hands, 2471 Minimum Number of Operations to Sort a Binary Tree by Level (swaps = n − number
  of cycles).
- 189 Rotate Array (cycle-leader rotation), 1920 Build Array from Permutation.
- 2360 Longest Cycle in a Graph (general functional graph with tails and dead ends).

## Edge cases

- The identity permutation (every cycle has length 1).
- A single cycle through all indices.
- A single element.

## Related problems

- 457 Circular Array Loop, 287 Find the Duplicate Number, 765 Couples Holding Hands, 2360.
