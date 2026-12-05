## The task

Design an array with snapshots: `set(index, val)`, `snap()` (takes a snapshot and returns its id, starting
at 0), and `get(index, snap_id)` (the value at `index` at the time of that snapshot). All values start
at 0.

## Background

**Copying the array at every snapshot is too expensive**: O(length) time and memory per `snap`, 2.5 · 10⁹
cells in the worst case here.

**Store changes, not copies.** Most cells do not change between two snapshots. Keep, for every index, a
list of `(snap id, value)` pairs recorded **only when the index is set**. The snap ids in each list are
increasing, because the snapshot counter only grows.

- `set`: if the last entry already belongs to the current snap id, overwrite its value; otherwise append a
  new entry.
- `snap`: increment the counter. O(1).
- `get(index, snap_id)`: the value in force at that snapshot is the one from the **last entry with
  `snap id ≤ snap_id`**: a binary search in the index's list.

Starting every list with `(0, 0)` makes "never set" return 0 without a special case.

**Why the entry's id is the id of the *next* snapshot.** A value set while the counter is `k` is what
snapshot `k` will capture; it is also what all later snapshots see until the next change.

**This is the persistent-data pattern** of [problem 981](../0981-time-based-key-value-store/README.md)
(time-based key-value store): version histories with binary search by version. The same idea, with
structure sharing instead of lists, gives persistent segment trees and the copy-on-write snapshots of file
systems and databases.

## Approaches

### 1. Per index a list of (snap id, value) recorded only when the value is set; get binary-searches the last entry not after the snapshot

**Complexity.** O(1) per `set` and `snap`, O(log s) per `get`; memory proportional to the number of `set`
calls.

<!-- code: history_per_index -->

## The general form

See [problem 911](../0911-online-election/README.md): state as a function of time, queried by binary
search.

- 1146 Snapshot Array.
- 981 Time Based Key-Value Store.
- 911 Online Election.
- 2034 Stock Price Fluctuation.

## Edge cases

- `get` for an index that was never set (0).
- Several `set` calls on one index between two snapshots (the last wins).
- Snapshots without any change in between.
- A `set` after the queried snapshot (must not be visible).

## Related problems

- 981 Time Based Key-Value Store, 911, 706.
