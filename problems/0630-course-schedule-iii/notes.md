## The task

Each course has a `duration` and a `lastDay` by which it must be **finished**. Courses are taken one at a time,
starting on day 1 with no gaps required. Return the maximum number of courses that can be taken.

## Background

**Fact 1: any feasible set can be taken in order of deadline.** If a set of courses can be scheduled at all, it
can be scheduled sorted by `lastDay` (swapping two adjacent courses so that the earlier deadline comes first
never breaks a deadline: an exchange argument). So sort by deadline and decide, for each course in that order,
whether it belongs to the chosen set.

**Fact 2: a greedy that can change its mind.** Go through the courses by deadline and **tentatively take every
one**. If the total time now exceeds the current course's deadline, **remove the longest course taken so far**
(which may be the current one).

Why this is right:

- removing one course restores feasibility: before the current course was added the schedule was feasible, and
  the removed course is at least as long as the one just added, so the total time is no larger than before;
- the **number** of courses is as large as it can be (we removed one after adding one: no loss compared with
  skipping the current course);
- among all ways to keep that number, removing the **longest** leaves the **smallest total time**, which is the
  best possible position for all later decisions.

So the invariant is: *after processing a prefix, the heap holds a maximum-size feasible set with the minimum
possible total duration.* A max-heap of durations provides "the longest so far".

This is **greedy with regret** (swap out a previous choice when a better use of the resource appears), the
pattern of 871 (refuelling stops), 1642 (ladders and bricks), 1353 and 2599.

**The DP view** (and the proof of the invariant): `least[j]` = the smallest total time needed to complete `j` of
the courses seen so far; a course can extend `least[j − 1]` if the sum respects its deadline. O(n²): too slow
for n = 10⁴, and a useful reference.

## Approaches

### 1. Take courses by deadline; when time runs over, drop the longest course taken so far

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: deadline_heap -->

### 2. DP: least total time to complete j courses among those seen (sorted by deadline)

**Complexity.** O(n²) time (marked slow); the reference for the tests.

<!-- code: dp_min_time -->

## The general form

*Greedy with a heap of past choices that can be undone:*

| Problem | Process in order of | Undo by removing |
|---|---|---|
| 630 Course Schedule III | deadline | the longest course taken |
| 871 Minimum Number of Refueling Stops | position | (add the largest fuel passed, when needed) |
| 1642 Furthest Building You Can Reach | building | move the smallest climb from ladders to bricks |
| 1353 Maximum Number of Events That Can Be Attended | day | attend the event that ends first |
| 502 IPO | capital | take the most profitable affordable project |

## Edge cases

- A course longer than its own deadline (never taken).
- Several courses with the same deadline.
- A long course taken early that must be dropped later for two short ones.
- A single course.

## Related problems

- 871 Minimum Number of Refueling Stops, 1642 Furthest Building You Can Reach, 1353, 502 IPO.
