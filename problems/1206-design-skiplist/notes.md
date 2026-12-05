## The task

Implement a **skip list** without library support: `search(target)`, `add(num)` (duplicates allowed) and
`erase(num)` (remove one occurrence; return whether it existed), each in O(log n) expected time.

## Background

**The idea: express lanes over a sorted linked list.** A sorted linked list needs O(n) to search because
it can only step to the next element. Add a second list containing roughly every other element, a third
with every fourth, and so on: a search runs along the highest lane until the next element would be too
large, drops one lane, and repeats. About log₂ n lanes and a constant number of steps per lane: O(log n).

**Randomisation instead of rebalancing.** Keeping the lanes perfectly regular under insertions would be
expensive. A skip list chooses the **height** of each new node at random: height 1 always, height 2 with
probability 1/2, height 3 with probability 1/4, … The expected number of nodes on level `k` is `n / 2^k`,
which gives O(log n) expected search time and O(n) expected memory (2 pointers per node on average), with
no rotations and no global restructuring.

**One routine does almost everything: the predecessor path.** Starting at the head sentinel on the top
level:

```text
for level from top down to 0:
    while next node on this level has value < target: move forward
    prev[level] = current node
```

- `search`: the node after `prev[0]` on level 0 is the candidate.
- `add`: choose a height `h`; splice the new node in after `prev[level]` for `level < h`.
- `erase`: if the candidate has the value, unlink it after `prev[level]` on each of its levels.

**Duplicates.** Equal values are stored as separate nodes. Because the predecessor path stops strictly
before the first node `≥ target`, the candidate is the **first** node with that value, and it is unlinked
only where `prev[level].next[level]` is that very node.

**Why skip lists are used in practice.** Performance comparable to balanced trees with much simpler code,
easy range scans (level 0 is a sorted list), and good behaviour under concurrency (Redis sorted sets,
LevelDB / RocksDB memtables, Java's `ConcurrentSkipListMap`).

## Approaches

### 1. Towers of forward pointers with random heights; every operation first finds, on each level, the last node smaller than the target

**Complexity.** O(log n) expected time per operation, O(n) expected space.

<!-- code: skiplist -->

## The general form

*Ordered dictionaries: balanced trees, skip lists, or sorted arrays with binary search.*

- 1206 Design Skiplist.
- 705 Design HashSet, 706 Design HashMap (unordered).
- 729 My Calendar I, 2034 Stock Price Fluctuation (uses of an ordered map).
- 295 Find Median from Data Stream.
- 707 Design Linked List.

## Edge cases

- Operations on an empty list.
- Duplicate values (erase removes one).
- Values inserted in descending order.
- Erasing a value that is absent.

## Related problems

- 707 Design Linked List, 705, 729.
