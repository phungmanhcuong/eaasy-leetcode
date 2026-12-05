## The task

Design a structure that stores string keys with counts: `inc(key)` adds 1 (inserting the key with count 1),
`dec(key)` subtracts 1 (removing the key at 0), `getMaxKey()` and `getMinKey()` return a key with the largest /
smallest count (or `""`). **Every operation must be O(1) on average.**

## Background

**Why the usual tools are not enough.** A hash map gives counts in O(1) but not the extremes. A heap or a
balanced tree gives the extremes with O(log n) updates. O(1) for everything needs a structure built for the
special shape of the updates.

**The key observation: counts change by exactly 1.** A key never jumps: it moves from count `c` to `c + 1` or
`c − 1`. If all keys with the same count are grouped in a **bucket**, and the buckets are kept in a **doubly
linked list ordered by count**, then a key only ever moves to a **neighbouring** bucket (creating it if the
neighbouring count does not exist yet). No searching is ever needed.

```text
head ⇄ [count 1: c] ⇄ [count 2: b] ⇄ [count 5: a, d] ⇄ tail
         min                              max
```

- `bucketOf`: hash map key → its bucket (to find where the key is);
- each bucket: a set of keys (O(1) insert/delete, any element as the answer);
- **empty buckets are unlinked immediately**, so the first and last buckets always hold real minima and maxima.

Operations:

```text
inc(key):  from = key's bucket (or the head sentinel for a new key)
           to   = from.next if its count is from.count + 1, else a new bucket inserted right after from
           move the key; unlink `from` if it became empty
dec(key):  the mirror image towards the front; at count 1 the key is removed altogether
max/min:   any key of the last / first bucket
```

Sentinel head and tail nodes remove all null checks at the ends, as in problem 146.

**The family.** This is the "hash map + doubly linked list" design of the LRU cache (146), with the list
ordered by count instead of by recency, and it is the core of the O(1) LFU cache (460), which adds recency
order inside each bucket.

## Approaches

### 1. Doubly linked list of count buckets + map from key to its bucket

**Complexity.** O(1) average for all four operations; O(n) memory.

**Choose it when** asked this question.

<!-- code: bucket_list -->

### 2. A plain counter; scan all keys for the maximum and minimum

**Complexity.** `inc`/`dec` O(1), queries O(n) (marked slow: it does not meet the requirement). The reference
for the tests.

<!-- code: counter_scan -->

## The general form

*O(1) structures built from a hash map plus a linked list:*

| Problem | The list is ordered by | Each node holds |
|---|---|---|
| 146 LRU Cache | recency of use | one key |
| 432 All O`one Data Structure | count | the set of keys with that count |
| 460 LFU Cache | frequency | keys with that frequency, in recency order |
| 380 Insert Delete GetRandom O(1) | (array instead of list) | one value |
| 716 Max Stack | insertion order, plus an ordered index | one value |

## Edge cases

- Queries on an empty structure.
- A key whose count returns to 0 (it must vanish) and is added again later.
- A new count that falls between two existing buckets.
- A bucket that empties when its only key moves.

## Related problems

- 460 LFU Cache, 146 LRU Cache, 380 Insert Delete GetRandom O(1), 716 Max Stack.
