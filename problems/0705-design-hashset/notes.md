## The task

Implement a set of integers (keys from 0 to 10⁶) with `add`, `remove` and `contains`, without using a built-in
hash table.

## Background

**How a hash table works.** An array of **buckets** and a **hash function** that maps a key to a bucket index.
All operations go to one bucket, so their cost is the bucket's size:

```text
index = hash(key) mod number_of_buckets
```

Different keys can land in the same bucket (a **collision**). Two families of solutions:

- **separate chaining**: each bucket holds a small collection (a linked list, or a tree in Java's `HashMap`
  when a bucket grows) of all its keys;
- **open addressing**: all keys live in the array itself; on a collision, probe further slots (linear probing,
  double hashing); deletions need tombstones.

**Load factor and resizing.** With `n` keys in `m` buckets, an average bucket holds `n / m` keys. Real
implementations keep this ratio below a threshold (0.75 in Java) by **doubling the array and re-inserting**
everything when it is exceeded; the occasional O(n) rebuild averages out to O(1) per insertion (amortised).
The fixed 1009 buckets here are enough for 10⁴ operations (about 10 keys per bucket at worst).

**Why a prime number of buckets.** With `key mod m`, keys that share a common factor with `m` crowd into few
buckets (think of even keys with `m = 1000`); a prime `m` avoids such patterns. Production tables instead mix
the bits of the hash first and use powers of two.

**Direct addressing.** When the key range is small and known (here 0 … 10⁶), the key can index an array
directly: no hashing, no collisions, O(1) worst case, memory proportional to the **range** (one bit per key
with a bitset). This is the right answer when the range is small, and the idea behind counting arrays.

## Approaches

### 1. Array of buckets (lists); the key's remainder selects the bucket

**Complexity.** O(1) on average, O(bucket size) per operation.

**Choose it when** asked to implement a hash table.

<!-- code: chained_buckets -->

### 2. A boolean array indexed by the key itself

**Complexity.** O(1) per operation, O(key range) memory.

**Choose it when** the key range is small.

<!-- code: direct_address -->

## The general form

*Build a container from an array plus an index function:*

- 705 Design HashSet, 706 Design HashMap (buckets with chaining).
- 380 Insert Delete GetRandom O(1) (hash map + array).
- 146 LRU Cache (hash map + doubly linked list).
- 1146 Snapshot Array, 981 Time Based Key-Value Store (map of sorted histories).
- 208 Implement Trie (an alternative index for strings).

## Edge cases

- Removing a key that is absent.
- Adding a key twice.
- Keys that collide in one bucket.
- The boundary keys 0 and 10⁶.

## Related problems

- 706 Design HashMap, 380 Insert Delete GetRandom O(1), 217 Contains Duplicate, 146 LRU Cache.
