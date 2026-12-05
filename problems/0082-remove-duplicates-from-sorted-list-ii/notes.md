## The task

In a sorted linked list, remove **every** node whose value occurs more than once, so that only values that were
unique remain. (Problem 83 keeps one copy of each value; this one keeps none.)

## Background

Sorted means equal values form **runs**. The list is a sequence of runs, and the rule per run is: length 1 →
keep, length ≥ 2 → remove entirely.

Two things make this harder than problem 83:

- **The head itself may go**, and so may every node. A **dummy head** gives the first run a predecessor and makes
  "return the new head" uniform (`dummy.next`).
- **The node before a run must be remembered.** To cut a run out, the last *kept* node (`prev`) has to be linked
  to the first node after the run. After a cut, `prev` must **not** advance: the node it now points to may be the
  start of another run that will be removed too (`1, 1, 2, 2`).

The loop therefore has two branches with different pointer movements, and stating which pointer moves in which
branch is the whole solution:

| Situation at `cur` | Action |
|---|---|
| `cur` starts a run of length ≥ 2 | move `cur` past the run; `prev.next = cur`; `prev` stays |
| `cur` is alone | `prev = cur`; `cur = cur.next` |

## Approaches

### 1. Loop with a dummy head, cut out whole runs

**Complexity.** Every node is visited once: O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion on the head run

The cleaned list is: if the head is unique, the head followed by the cleaned rest; otherwise the cleaned list
that starts after the head's run.

**Complexity.** O(n) time; stack depth up to n (at most 300 nodes here).

**Choose it when** the list is short; the two cases of the definition are the two cases of the code.

<!-- code: recursive -->

## The general form

*Process a sorted sequence run by run, keeping or dropping whole runs:*

- 83 Remove Duplicates from Sorted List: keep the first node of each run.
- 82 (this one): keep only runs of length 1.
- 1836 Remove Duplicates From an Unsorted Linked List: not sorted → count first with a hash map, then the same
  cutting.
- 26 / 80 on arrays: the read/write-pointer versions.
- 2487 Remove Nodes From Linked List: the removal rule looks at what follows (a monotonic stack or reversal).

## Edge cases

- The head is part of a run; all nodes are removed.
- Two runs directly after each other.
- A run at the tail.
- Empty list; single node.

## Related problems

- 83 Remove Duplicates from Sorted List, 26 / 80 Remove Duplicates from Sorted Array, 203 Remove Linked List
  Elements, 1836.
