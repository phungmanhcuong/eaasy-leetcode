## The task

Build a cache with a fixed capacity and two operations, both in O(1) average time:

- `get(key)`: the value, or −1 when the key is absent;
- `put(key, value)`: insert or update. When a new key would exceed the capacity, the **least recently used** key is
  removed first. Both `get` and `put` count as a use.

## Background

**What a cache needs.** A cache keeps a small part of a large data set close at hand. When it is full, something
must go, and the *eviction policy* decides what. LRU bets that what was used recently will be used again soon
(locality of reference). It is the default policy of many real systems: operating-system page caches, database
buffer pools, `functools.lru_cache`, CDN and browser caches.

**Why one data structure is not enough.** Two questions must be answered in O(1):

| Question | Structure that answers it in O(1) | What it cannot do |
|---|---|---|
| "Where is key k?" | hash map | knows nothing about order of use |
| "Which key is the oldest? Move this one to newest." | doubly linked list | finding a key takes O(n) |

So the two are **combined**: the list holds the entries in order of use; the map points from each key straight to
its list node. This "index into a linked list" is one of the most reused design ideas.

**Why doubly linked.** Removing a node from the middle needs its predecessor. With a `prev` pointer that is O(1);
with a singly linked list it would be a walk.

**Why placeholders at both ends.** With a fixed `head` and `tail` node, every real node always has two neighbours,
so `unlink` and `addFirst` have no "is this the first / last node?" branches. It is the dummy-head idea from
problem 2, used at both ends.

## Approaches

### 1. Hash map + doubly linked list, written out

- `get`: look the node up; move it to the front; return its value.
- `put` on an existing key: update, move to the front.
- `put` on a new key: if full, unlink the node before `tail` and delete **its key** from the map (this is why a
  node stores its key, not only its value); then insert the new node at the front.

**Complexity.** Every operation is a constant number of map operations and pointer changes: O(1) average. Space
O(capacity).

**Choose it when** the interviewer wants the mechanism, which is the usual intent of this problem, or when the
language has no ordered map.

<!-- code: hash_map_linked_list -->

### 2. The library's ordered map

Java's `LinkedHashMap` with `accessOrder = true` and Python's `OrderedDict` are exactly approach 1, already built:
a hash map whose entries are also threaded on a doubly linked list.

**Complexity.** The same: O(1) per operation.

**Choose it when** writing real code: less to get wrong. In Java, production code would override
`removeEldestEntry`; that needs a subclass, so the version here removes the first entry by hand to stay in one
class.

> [!NOTE]
> A plain Python `dict` keeps insertion order too, and "delete, then insert again" moves a key to the end. It works,
> but `OrderedDict.move_to_end` states the intent and is O(1) without re-hashing the value.

<!-- code: ordered_map -->

## The general form

*A map that also keeps its entries in some order, with O(1) updates:* hash map → node of a linked structure.

- **LFU cache (460):** one list per use-count, plus a map from count to list; the same node-moving, one level up.
- **All O(1) data structure (432):** a list of buckets ordered by count.
- **Time-based expiry:** order the list by last write instead of last use.
- **Insert / delete / get-random in O(1) (380):** the same pairing with an *array* instead of a list: a map from
  value to array index, and "swap with the last element" as the O(1) delete.

## Edge cases

- Capacity 1.
- `put` on an existing key when the cache is full: nothing is evicted.
- `get` on a missing key must not change the order.
- A `get` saves a key from the next eviction.

## Related problems

- 460 LFU Cache, 432 All O(1) Data Structure, 380 Insert Delete GetRandom O(1), 1472 Design Browser History.
