## The task

Implement a map from integer keys to integer values (both 0 … 10⁶) with `put` (insert or overwrite), `get`
(−1 if absent) and `remove`, without using a built-in hash table.

## Background

[Problem 705](../0705-design-hashset/README.md) with a value attached to each key. The bucket array, the hash
function, collisions, load factor and resizing are as described there; what changes is the content of a
bucket: **(key, value) pairs**.

**The three operations on a bucket.**

- `put`: search the bucket for the key; if found, **overwrite the value in place**; otherwise append a new
  pair. Appending without searching would leave two entries for one key.
- `get`: search the bucket; return the value or −1.
- `remove`: delete the pair with that key, if any.

**"Absent" versus "value 0".** A map must distinguish a missing key from a key whose value is 0. In the
chained version absence is structural (no pair in the bucket). In the direct-address version a **sentinel**
outside the value range (−1) marks absence; the array must be initialised with it. If every integer were a
legal value, a parallel boolean array (or an `Integer[]` with nulls) would be needed.

**Keeping buckets short.** Real hash maps resize when the load factor passes a threshold, and Java converts
long chains into balanced trees so that even adversarial collisions cost O(log n). Open addressing (probing
within the array) is the cache-friendly alternative used by Python's `dict`.

## Approaches

### 1. Array of buckets holding (key, value) pairs

**Complexity.** O(1) on average per operation.

**Choose it when** asked to implement a hash map.

<!-- code: chained_buckets -->

### 2. An array indexed by the key, with -1 for absent

**Complexity.** O(1) per operation, O(key range) memory (4 MB of ints here).

**Choose it when** the key range is small and known.

<!-- code: direct_address -->

## The general form

See [problem 705](../0705-design-hashset/README.md).

- 706 Design HashMap, 705 Design HashSet.
- 146 LRU Cache, 460 LFU Cache (a map plus recency / frequency lists).
- 981 Time Based Key-Value Store (a map to sorted lists).
- 1396 Design Underground System (maps keyed by ids and pairs).

## Edge cases

- `get` or `remove` on an absent key.
- Overwriting an existing key (one entry must remain).
- A stored value of 0.
- Several keys in the same bucket; removing one of them.

## Related problems

- 705 Design HashSet, 146 LRU Cache, 380 Insert Delete GetRandom O(1).
