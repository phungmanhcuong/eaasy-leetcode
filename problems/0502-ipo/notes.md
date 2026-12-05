## The task

You start with capital `w` and may complete at most `k` projects, one at a time. Project `i` can be started
only if the current capital is at least `capital[i]`; finishing it **adds** `profits[i]` to the capital (the
required capital is not spent). Return the largest final capital.

## Background

**The greedy choice.** Capital never decreases, so finishing a project can only unlock more projects, never
block any. Therefore, at each step, the best move is simply **the most profitable project that is currently
affordable**: it gives the largest capital afterwards, which leaves the largest set of options for all later
steps (an exchange argument: swapping any other choice for it never hurts).

**Doing it efficiently: two orderings, used in sequence.** Each step needs "the maximum profit among projects
with `capital ≤ w`", and `w` only grows. That is a job for the combination

- **sort by required capital** and keep a pointer: as `w` grows, the pointer moves forward over the projects
  that have just become affordable (each project is passed once);
- a **max-heap of profits** of the affordable projects: pop the top to pick the next project.

Each project enters the heap once and leaves at most once: O(n log n + k log n).

If the heap is empty when a project should be picked, nothing is affordable and nothing ever will be (capital
cannot grow without doing a project): stop early.

**The pattern: "unlock by one key, choose by another".** Sort by the key that controls availability, sweep a
pointer as the threshold moves monotonically, and keep the available items in a heap ordered by the key that
controls preference. The same structure solves:

- 1642 Furthest Building You Can Reach, 871 Minimum Number of Refueling Stops (take the best past option when
  needed);
- 630 Course Schedule III, 1353 Maximum Number of Events That Can Be Attended (sorted by deadline / start, heap
  by duration / end);
- 1834 Single-Threaded CPU, 2402 Meeting Rooms III (tasks become available over time).

## Approaches

### 1. Sort projects by required capital; a max-heap holds the profits of the affordable ones

**Complexity.** O(n log n) for the sort plus O((n + k) log n) heap work.

**Choose it when** asked this question.

<!-- code: sort_and_max_heap -->

### 2. k times: scan all projects for the best affordable one

**Complexity.** O(k·n): too slow for k, n = 10⁵ (marked slow). The greedy stated without data structures, and
the reference for the tests.

<!-- code: scan_for_best -->

## The general form

*Items become available as a threshold rises; always take the best available:* a sorted list with a pointer
plus a heap.

| Problem | Available when | Take the |
|---|---|---|
| 502 IPO | capital ≤ current capital | largest profit |
| 1834 Single-Threaded CPU | enqueue time ≤ now | shortest processing time |
| 1353 Maximum Number of Events | start day ≤ today | earliest end |
| 871 Minimum Number of Refueling Stops | station position ≤ reach | most fuel (taken lazily) |
| 857 / 1383 (min cost to hire, max performance) | sorted by ratio / efficiency | heap of the k best |

## Edge cases

- No affordable project at the start (the capital stays `w`).
- `k` larger than the number of projects.
- A very profitable project that needs an earlier one to unlock it.
- Projects with zero profit or zero required capital.

## Related problems

- 1642 Furthest Building You Can Reach, 871 Minimum Number of Refueling Stops, 630 Course Schedule III, 1834.
