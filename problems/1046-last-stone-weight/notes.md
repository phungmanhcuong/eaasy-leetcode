## The task

Repeatedly smash the **two heaviest** stones together: equal stones are both destroyed; otherwise the
lighter one is destroyed and the heavier one loses that weight. Return the weight of the last stone (0 if
none remains).

## Background

**"Repeatedly take the largest" is the definition of a priority queue.** A max-heap gives the two heaviest
stones in O(log n) each and accepts the remainder back in O(log n). At most `n − 1` rounds: O(n log n).

**Language notes.** Java: `PriorityQueue` with `Collections.reverseOrder()`. Python: `heapq` is a min-heap;
push the negated weights.

**Why not sort once.** The remainder inserted after each round can land anywhere in the order; re-sorting
every round costs O(n² log n). (With weights ≤ 1000 a counting array of buckets is another O(n + W)
option.)

**Do not confuse with problem 1049** (last stone weight II), where **any** two stones may be chosen: that is
a partition problem solved by subset-sum DP, not by a heap.

**Heap simulations.** 703 (k-th largest in a stream), 1962 (remove stones to minimise the total), 2208, 2530
(apply the operation to the maximum k times), 502 (IPO), 1642.

## Approaches

### 1. Max-heap: repeatedly remove the two heaviest stones and push back their difference

**Complexity.** O(n log n) time, O(n) space.

<!-- code: max_heap -->

## The general form

*A process that always acts on the current extreme element: simulate with a heap.*

- 1046 Last Stone Weight.
- 1962 Remove Stones to Minimize the Total, 2530 Maximal Score After Applying K Operations.
- 215 Kth Largest Element in an Array, 703.
- 1167 Minimum Cost to Connect Sticks (two smallest: Huffman).
- 1049 Last Stone Weight II (free choice: subset-sum DP instead).

## Edge cases

- One stone.
- Everything cancels (0).
- Equal heaviest stones.

## Related problems

- 1049 Last Stone Weight II, 1167, 703.
