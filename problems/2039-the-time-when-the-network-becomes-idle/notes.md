## The task

Server 0 is the master. At second 0 every other server sends a message to the master; messages take the shortest
path (1 second per hop) and the reply comes straight back. A server resends every `patience[i]` seconds until it gets
a reply. When does the network become idle (no messages travelling)?

## Background

**BFS from the master** gives each server's distance `d`. Its first reply arrives at `2d`.

**The last resend.** Resends happen at `0, p, 2p, …` while no reply has arrived, so the last one is at the largest
multiple of `p` **before** `2d`: `((2d − 1) / p) · p`. Its reply arrives `2d` later. The network is idle one second
after the latest such arrival.

## Approaches

### 1. BFS gives each server's distance d to the master; the reply arrives after 2d seconds; the last resend happens at the last multiple of patience before that; the server goes quiet after last resend + 2d; take the latest + 1

**Complexity.** O(n + E).

<!-- code: bfs_then_last_resend -->

## The general form

*Timed processes on a graph: shortest distances first, then a formula per node.*

- 2039 The Time When the Network Becomes Idle.
- 743 Network Delay Time.

## Edge cases

- Patience longer than the round trip (no resends).

## Related problems

- 743.
