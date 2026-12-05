## The task

Record tweets as `(name, time in seconds)`. A query asks, for one name and a time range `[start, end]`, how
many tweets fall in each consecutive chunk of a minute (60 s), an hour (3600 s) or a day (86400 s), starting
from `start`. The last chunk may be shorter.

## Background

**Keep each name's times sorted.** Then a query can jump straight to the first time ≥ `start` (binary
search) and stop after the last time ≤ `end`.

**Which chunk?** A time `t` falls in chunk `(t − start) / size` (integer division). There are
`(end − start) / size + 1` chunks, and empty chunks must still appear as 0.

**Design choices.** A sorted list (insert with binary search) or an ordered map (`TreeMap` in Java with
counts per time). Both keep queries proportional to the tweets in range plus the number of chunks.

**Related time-series designs:** 981 (time-based key-value store), 362 (hit counter), 1146.

## Approaches

### 1. Keep each tweet name's times; for a query, cut the range into chunks and count the times falling in each chunk

**Complexity.** O(log n) per record (plus list shifting in Python), O(log n + tweets in range + chunks) per
query.

<!-- code: sorted_times_buckets -->

## The general form

*Count events per time bucket over a range: sorted timestamps and integer division.*

- 1348 Tweet Counts Per Frequency.
- 362 Design Hit Counter.
- 981 Time Based Key-Value Store.

## Edge cases

- A name never recorded (all zeros).
- Two tweets at the same time.
- Times just outside the range.
- A last chunk that is shorter than the others.

## Related problems

- 362, 981.
