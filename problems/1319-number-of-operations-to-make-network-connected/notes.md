## The task

`n` computers are linked by cables. You may unplug any cable and plug it between two other computers.
Return the fewest such moves needed to connect all computers, or −1 if impossible.

## Background

**Enough cables?** Connecting `n` computers needs at least `n − 1` cables. With fewer, it is impossible no
matter how you move them.

**With enough cables, the answer is (number of groups) − 1.** Count the connected groups (with union-find
or a graph search). Joining `g` groups into one needs `g − 1` new links.

**Where do the spare cables come from?** Inside a group of size `s`, only `s − 1` cables are needed to keep
it connected; any extra cable makes a loop and can be moved without breaking the group. If the total number
of cables is at least `n − 1`, there are always at least `g − 1` such extra cables.

**Related:** 547 (count groups), 684 (redundant connection), 947 (items minus groups), 1584 (minimum spanning
tree).

## Approaches

### 1. If there are fewer than n - 1 cables it is impossible; otherwise the answer is (number of connected groups) - 1

**Complexity.** O(n + cables) time (almost linear with union-find).

<!-- code: union_find_components -->

## The general form

*Connect separate groups: groups − 1 links.*

- 1319 Number of Operations to Make Network Connected.
- 547 Number of Provinces.
- 684 Redundant Connection.
- 947 Most Stones Removed with Same Row or Column.

## Edge cases

- Too few cables (−1).
- Already connected (0).
- A single computer.
- Duplicate cables between the same two computers (spare cables).

## Related problems

- 547, 684, 947.
