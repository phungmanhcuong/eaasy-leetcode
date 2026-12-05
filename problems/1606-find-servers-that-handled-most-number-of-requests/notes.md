## The task

`k` servers handle requests. Request `i` arrives at `arrival[i]` and takes `load[i]` time. It goes to server
`i mod k` if that server is free; otherwise to the next free server after it (wrapping around); if all are
busy, it is dropped. Return the servers that handled the most requests.

## Background

**Two collections.**

- **Busy servers**, in a heap ordered by when they finish. Before each request, move every server that has
  finished back to the free collection.
- **Free servers**, kept sorted. "The first free server at or after `i mod k`, wrapping around" is one search
  in a sorted set (Java `TreeSet.ceiling`), or a binary search in a sorted list.

Then count how many requests each server handled.

**Size.** 10⁵ requests, each with a few O(log k) steps. (The Python list version pays O(k) to insert, which is
still fine for these limits.)

## Approaches

### 1. Keep free servers in a sorted set and busy servers in a heap by finish time; for request i take the first free server at or after i mod k, wrapping around

**Complexity.** O(n log k) time, O(k) space.

<!-- code: free_set_busy_heap -->

## The general form

*Assign jobs to machines over time: a heap of busy machines by finish time, plus a structure for picking the
right free machine.*

- 1606 Find Servers That Handled Most Number of Requests.
- 1882 Process Tasks Using Servers.
- 2402 Meeting Rooms III.

## Edge cases

- All servers busy (the request is dropped).
- A server finishing exactly when a request arrives (it is free).

## Related problems

- 1882, 2402.
