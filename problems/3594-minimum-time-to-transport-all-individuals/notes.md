## The task

`n` people must cross a river with one boat that holds at most `k` people. A trip with a group takes (the slowest person's time) × `mul[stage]`.
After each trip (forward or back), the stage moves forward by the whole number of minutes the trip took, modulo `m`. Someone must bring the boat back
each time people are still waiting. Return the least total time, or −1.

## Background

**A shortest path over situations.** A situation is: who is still at the base, the current stage, and which side the boat is on. There are at most
`2¹² · 5 · 2` of them.

- Boat at the base: any group of up to `k` people still there may cross.
- Boat on the far side: any one person there may row back.

Each move takes a known time (with `mul` and the stage), so Dijkstra finds the fastest way to "nobody at the base". If that cannot be reached
(for example `k = 1` with 2 or more people), return −1.

## Approaches

### 1. Dijkstra over (who is still at the base, current stage, which side the boat is on); a forward trip takes a group of up to k people from the base, a return trip brings one person back; each trip's time is (slowest time) * mul[stage], and the stage moves on by the whole minutes of the trip

**Complexity.** O(2ⁿ · m · 2ⁿ) moves in the worst case.

<!-- code: dijkstra_groups -->

## The general form

*River-crossing puzzles: Dijkstra (or BFS) over "who is where" plus the extra state.*

- 3594 Minimum Time to Transport All Individuals.
- 882 Reachable Nodes In Subdivided Graph.

## Edge cases

- One person (one trip).
- Boat for one, two or more people (impossible: −1).

## Related problems

- 1494.
