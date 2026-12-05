## The task

Method `k` has a bug. Every method it calls (directly or through others) is *suspicious*. Remove all suspicious methods, but only if no other
method calls one of them; otherwise remove nothing. Return the methods that remain.

## Background

**Two steps.**

1. Walk the calls from `k` to find every suspicious method.
2. Check every call: if a non-suspicious method calls a suspicious one, nothing can be removed.

## Approaches

### 1. Mark every method reachable from k as suspicious; if any other method calls a suspicious one, nothing can be removed; otherwise remove all suspicious methods

**Complexity.** O(n + e).

<!-- code: reach_from_k -->

## The general form

*"Everything reachable from X": a DFS or BFS from X.*

- 3310 Remove Methods From Project.
- 1971 Find if Path Exists in Graph.

## Edge cases

- A cycle back to `k`.

## Related problems

- 1971.
