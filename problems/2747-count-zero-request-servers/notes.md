## The task

There are `n` servers and a log of (server, time) requests. For each query `q`, count the servers that got **no** request
in the time range `[q − x, q]`.

## Background

**Answer the queries in time order.** Sort the logs by time and the queries by time. Then the range `[q − x, q]` only moves
forward, so two pointers can slide it over the sorted logs.

**Keep the window's counts.** For each server, count its requests inside the window, and keep how many servers have at least
one. A request entering the window may turn a server busy; one leaving may turn it idle. The answer is `n − busy`.

## Approaches

### 1. Sort the logs by time and the queries by time; slide a window [q - x, q] over the logs, keeping a request count per server and how many servers have at least one; answer n minus that

**Complexity.** O(L log L + Q log Q).

<!-- code: time_window -->

## The general form

*Many time-window queries: sort them, slide one window, keep counts.*

- 2747 Count Zero Request Servers.
- 1851 Minimum Interval to Include Each Query.

## Edge cases

- Queries given out of order.
- A request exactly at `q − x` (inside).

## Related problems

- 1851.
