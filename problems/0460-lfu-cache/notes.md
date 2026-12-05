## The task

Design a cache with a fixed capacity and **least-frequently-used** eviction: `get(key)` returns the value or
−1; `put(key, value)` inserts or updates, and when the cache is full it first evicts the key with the smallest
use count, breaking ties by evicting the **least recently used** among them. Both operations count as a use and
must run in O(1) on average.

## Background

**Two orderings at once.** The victim is the minimum of the pair *(frequency, time of last use)*. A heap keyed
by that pair works in O(log n). O(1) needs the observation used in problem 432 (All O`one): **a frequency only
ever goes up by exactly 1**, so keys can be kept in **buckets by frequency**, and a use moves a key to the
neighbouring bucket.

**The structure.**

- `value`, `freq`: hash maps from key to its value and its use count;
- `keysAt[f]`: the keys with frequency `f`, **in order of last use** (an ordered set: `LinkedHashSet` in Java,
  `OrderedDict` in Python; this is the LRU list of problem 146, one per frequency);
- `minFreq`: the smallest frequency currently present.

**A use** (`get` or an updating `put`): remove the key from `keysAt[f]`, append it to the end of
`keysAt[f + 1]`. If bucket `f` became empty and `f` was the minimum, the minimum is now `f + 1` (the key itself
is there).

**An insertion:** if full, evict the **first** key of `keysAt[minFreq]` (least frequent, and the oldest among
those). Then add the new key to bucket 1 and set `minFreq = 1`: a brand-new key always has the lowest
frequency. This reset is what makes maintaining `minFreq` trivial; it never has to be searched for.

**Why `minFreq` needs no search on eviction.** Eviction is always followed by inserting a key with frequency 1,
so whatever the evicted bucket looks like afterwards, the minimum becomes 1.

**Compared with LRU (146):** LRU keeps one recency list; LFU keeps one recency list **per frequency** plus the
pointer to the lowest non-empty one.

## Approaches

### 1. Map key -> (value, frequency); per frequency an ordered set of keys; track the minimum frequency

**Complexity.** O(1) average per operation, O(capacity) memory.

**Choose it when** asked this question.

<!-- code: frequency_buckets -->

### 2. Plain maps; on eviction scan for the least frequent, least recently used key

**Complexity.** `get` O(1); `put` O(n) when it must evict (marked slow). It states the policy directly and is
the reference for the tests.

<!-- code: scan_for_victim -->

## The general form

See the table in [problem 432](../0432-all-oone-data-structure/README.md) (hash map + linked list designs).
Cache policies:

| Policy | Evicts | Structure |
|---|---|---|
| LRU (146) | least recently used | one recency list + map |
| LFU (460) | least frequently used, then least recent | a recency list per frequency + minimum pointer |
| FIFO | oldest insertion | a queue |
| TTL-based (2622 Cache With Time Limit) | expired entries | timestamps, lazy removal |

## Edge cases

- Capacity 1.
- Updating an existing key (changes the value and counts as a use; never evicts).
- Ties in frequency (the least recently used key goes).
- A freshly inserted key being the next victim (frequency 1).

## Related problems

- 146 LRU Cache, 432 All O`one Data Structure, 380 Insert Delete GetRandom O(1), 1756.
