## The task

A tree has a value on each node. One operation picks an edge and XORs **both** its ends with `k`. Return the largest possible sum of all
values.

## Background

**Any even number of nodes can be flipped.** Doing the operation on every edge of a path flips only the path's two end nodes (the middle
nodes are flipped twice and come back). So any pair of nodes can be flipped, and so can any even-sized group. The tree shape does not
matter.

**Greedy.** Flip each node that gains from it. If that number is odd, one node must take its worse value: pick the one where the
difference between `x` and `x XOR k` is smallest.

## Approaches

### 1. XOR-ing along a path of edges flips just its two end nodes, so any even number of nodes can be flipped; flip every node that gains from it, and if that count is odd, undo the flip that costs least (or add the one that loses least)

**Complexity.** O(n).

<!-- code: even_flips -->

## The general form

*Operations that always change two things at once: only the parity of the count is limited.*

- 3068 Find the Maximum Sum of Node Values.
- 1558 Minimum Numbers of Function Calls to Make Target Array.

## Edge cases

- An odd number of helpful flips.

## Related problems

- 1558.
