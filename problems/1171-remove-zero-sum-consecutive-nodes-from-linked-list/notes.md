## The task

Repeatedly delete **consecutive runs of nodes that sum to 0** from a linked list until no such run exists.
Return the head of the final list (any valid result is accepted).

## Background

**Zero-sum runs are pairs of equal prefix sums.** With prefix sums `P` (and `P = 0` before the first node),
the nodes after position `a` up to position `b` sum to `P[b] − P[a]`. They cancel exactly when
`P[a] = P[b]`.

**Two passes with a hash map.**

1. Walk the list from a **dummy head** (prefix sum 0), recording for each prefix sum the **last** node at
   which it occurs.
2. Walk again, recomputing the prefix sums. At each node, set `node.next = last[prefix].next`: everything
   between this node and the last node with the same prefix sum cancels and is skipped in one jump.

Because the jump goes to the *last* occurrence, the surviving nodes have pairwise different prefix sums:
no zero-sum run remains.

**Why the dummy node.** A zero-sum run may start at the head; the dummy carries the prefix sum 0 "before
the list" and removes that special case.

**Single-pass variant.** Keep the map while walking; when a prefix sum repeats, unlink the run and
**delete from the map the prefix sums of the removed nodes** (they no longer exist). The two-pass version
avoids that bookkeeping.

**Checking.** Different removal orders can leave different lists. The tests verify that the result is the
input with disjoint zero-sum runs cut out and that no zero-sum run is left.

**The array version of the idea** is 560 (count subarrays with sum k), 325, 523, 1074; on linked lists the
same map stores nodes instead of indices.

## Approaches

### 1. Two passes: record the last node for every prefix sum, then link each node to the node after the last occurrence of its own prefix sum

**Complexity.** O(n) time, O(n) space.

<!-- code: prefix_sum_last_node -->

## The general form

*Subarrays with sum zero: positions with equal prefix sums.*

- 1171 Remove Zero Sum Consecutive Nodes from Linked List.
- 560 Subarray Sum Equals K, 325 Maximum Size Subarray Sum Equals k.
- 525 Contiguous Array.
- 82 Remove Duplicates from Sorted List II (dummy head and skipping runs).

## Edge cases

- The whole list sums to zero (empty result).
- A zero-sum run at the head.
- Single zeros.
- Nested or overlapping zero-sum runs.

## Related problems

- 560 Subarray Sum Equals K, 82, 203 Remove Linked List Elements.
