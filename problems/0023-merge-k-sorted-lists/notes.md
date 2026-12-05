## The task

Merge `k` sorted linked lists into one sorted list. `N` is the total number of nodes.

## Background

Merging two lists (problem 21) needs one comparison per output node. With `k` lists the question at every step is
*"which of the k front nodes is the smallest?"* Scanning all k fronts costs O(k) per node, O(N·k) in total. Two
standard ideas bring the factor `k` down to `log k`:

- **A priority queue (heap)** keeps the k front nodes and answers "smallest?" in O(log k).
- **Divide and conquer** merges lists pairwise; after each round half as many lists remain, so every node takes
  part in `log k` two-way merges.

Both reach O(N log k). This is also the lower bound for comparison-based merging: with k = N lists of one node the
task is sorting.

**Why merging the lists one after another is slow.** Folding list 2 into list 1, then list 3 into the result, …
walks the growing result again each time: O(N·k). The cure is balance: merge lists of similar size.

## Approaches

### 1. Min-heap of the k front nodes

Put the head of every non-empty list into a min-heap. Repeatedly remove the smallest node, append it to the
result, and insert its successor.

**Complexity.** N removals and at most N insertions on a heap of size ≤ k: O(N log k) time, O(k) space.

**Choose it when** the inputs are streams or iterators (only the fronts are available), or `k` lists arrive over
time. It is the general *k-way merge*.

> [!NOTE]
> Python's `heapq` compares tuples element by element. Two nodes with equal values would be compared next, and
> `ListNode` has no `<`. Putting the list index between value and node makes every tuple distinct before the node
> is reached.

<!-- code: min_heap -->

### 2. Merge pairs of lists in rounds

Round 1 merges lists (0,1), (2,3), …; round 2 merges the results, and so on, storing each result back in the
array.

**Complexity.** Each round touches every node once: O(N) per round, `⌈log₂ k⌉` rounds: O(N log k). Extra space
O(1) (the Python and Java versions reuse the input array).

**Choose it when** all lists are in memory: no heap, and usually the fastest in practice.

<!-- code: divide_conquer -->

### 3. Collect all values and sort

Ignore that the lists are sorted: copy the values, sort, build a new list.

**Complexity.** O(N log N) time, O(N) space. With k small against N this is asymptotically worse, yet often the
fastest in Python because the sort runs in C (and Timsort detects the existing sorted runs).

**Choose it when** a reference version is wanted, or pragmatically in a scripting language.

<!-- code: collect_sort -->

## The general form

*Take the smallest of k candidates, replace it by its successor, repeat* (k-way merge with a heap):

- 23 Merge k Sorted Lists: successor = next node.
- 378 Kth Smallest in a Sorted Matrix, 373 Find K Pairs with Smallest Sums: successor = next cell of the row.
- 264 Ugly Number II, 313 Super Ugly Number: successor = next multiple.
- 632 Smallest Range Covering Elements from K Lists: the heap plus the current maximum.
- External sorting: merge sorted runs from disk.

## Edge cases

- No lists; lists that are empty; a single list.
- Equal values in different lists (heap ties).
- An odd number of lists (one list has no partner in a round).

## Related problems

- 21 Merge Two Sorted Lists, 148 Sort List, 378, 373, 264, 632.
