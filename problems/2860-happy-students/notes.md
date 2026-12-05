## The task

A teacher picks a group of students. Student `i` is happy if:

- they are picked and the group has **more** than `nums[i]` students, or
- they are not picked and the group has **fewer** than `nums[i]` students.

Count the groups that make everyone happy.

## Background

**Only the group size `k` matters.** Students with `nums[i] < k` must be picked; students with `nums[i] > k` must not be;
anyone with `nums[i] = k` makes it fail. So for each `k` there is at most one good group: the `k` students with the smallest
numbers.

**Check each `k` after sorting.** It works when the `k`-th smallest number is below `k` and the next one is above `k`.

## Approaches

### 1. Sort; if k students are chosen, they must be the k with the smallest numbers, and it works when the k-th smallest is below k and the next one is above k; try every k

**Complexity.** O(n log n).

<!-- code: sorted_counts -->

## The general form

*Rules that depend only on the group size: try each size; the group is forced.*

- 2860 Happy Students.
- 1608 Special Array With X Elements Greater Than or Equal X.

## Edge cases

- Picking nobody (works if no number is 0).

## Related problems

- 1608.
