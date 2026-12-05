## The task

Design a key-value store with history: `set(key, value, timestamp)` stores a value (timestamps of `set`
calls are strictly increasing), and `get(key, timestamp)` returns the value set at the **largest timestamp ≤
the given one**, or `""` if there is none.

## Background

**An append-only timeline per key.** Because `set` is called with increasing timestamps, appending to a list
keeps each key's history **sorted** for free: no ordered-map structure is needed.

**`get` is a predecessor search.** Find the last entry with `time ≤ t`:

```text
i = number of entries with time ≤ t   (upper bound / bisect_right)
answer = values[i − 1] if i > 0 else ""
```

**Two parallel lists** (timestamps and values) keep the binary search on plain integers; a list of pairs
works equally well.

**If timestamps were not monotone**, the history would need a balanced search tree (`TreeMap.floorEntry` in
Java) or a sorted insert: O(log n) per `set`.

**The pattern: versioned data = snapshots + binary search by time.** See
[problem 911](../0911-online-election/README.md) (leader at time t); also 1146 (snapshot array: per-index
history of `(snap_id, value)`), 2034, and database concepts such as multi-version concurrency control.

## Approaches

### 1. Per key an append-only list of (timestamp, value); get binary-searches the last timestamp not after the query

**Complexity.** O(1) per `set`, O(log n) per `get`, O(n) space.

<!-- code: lists_and_binary_search -->

## The general form

See [problem 911](../0911-online-election/README.md): state as a function of time.

- 981 Time Based Key-Value Store.
- 1146 Snapshot Array.
- 911 Online Election.
- 729 My Calendar I, 2034 Stock Price Fluctuation.
- 706 Design HashMap (the unversioned base).

## Edge cases

- A query earlier than the key's first timestamp (`""`).
- An unknown key.
- A query exactly at a stored timestamp.
- A query far in the future (the latest value).

## Related problems

- 1146 Snapshot Array, 911 Online Election, 704 Binary Search.
