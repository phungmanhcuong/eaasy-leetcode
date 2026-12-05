## The task

Courses have durations and prerequisites (no cycles). Any number of courses can run at the same time. Return the
fewest months to finish them all.

## Background

**A course starts when its last prerequisite finishes.** So its finish time is its duration plus the latest finish
among its prerequisites. The answer is the latest finish overall: the longest path through the graph, weighted by
durations.

**Topological order** (Kahn's algorithm) makes sure every prerequisite is finished before a course is handled.

## Approaches

### 1. Go through courses in topological order; a course finishes at its own time plus the latest finish among its prerequisites; the answer is the latest finish

**Complexity.** O(n + E).

<!-- code: topo_finish_times -->

## The general form

*Longest path in a DAG: topological order with "max over parents".*

- 2050 Parallel Courses III.
- 1136 Parallel Courses.
- 207 Course Schedule.

## Edge cases

- No prerequisites (the longest single course).

## Related problems

- 1136, 207.
