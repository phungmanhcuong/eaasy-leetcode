## The task

Node 0 switches on at time 0. When a node switches on, it sends one signal along each outgoing edge, arriving after the edge's delay. A node switches on
once signals from `requiredSignals[i]` different incoming neighbours have arrived. Return each node's switch-on time, or −1.

## Background

**Process arrivals in time order.** Keep all pending arrivals in a min-heap. Take the earliest one: it adds one signal to its node. When a node's count
reaches its requirement, that arrival time is its answer, and it sends its own signals. New arrivals are never earlier than the current time, so the
heap order is always correct (just like Dijkstra).

There is at most one edge between two nodes, so each arrival comes from a different neighbour.

## Approaches

### 1. Handle signal arrivals in time order with a min-heap; each arrival adds one to its node's count, and the node switches on when the count reaches its requirement, which sends new signals along its edges

**Complexity.** O((n + m) log m).

<!-- code: events_in_time_order -->

## The general form

*Things that start after the k-th incoming event: an event heap in time order, counting events per node.*

- 4122 Earliest Signal Activation Times.
- 743 Network Delay Time.

## Edge cases

- Nodes waiting for neighbours that never switch on (−1).

## Related problems

- 743.
