## The task

Students stand in a queue; sandwiches are in a stack. The front student takes the top sandwich if it is the
kind they like; otherwise they go to the back of the queue. This stops when nobody in the queue wants the top
sandwich. How many students cannot eat?

## Background

**The order of the queue does not matter.** The queue keeps turning, so if **anyone** still wants the top
sandwich, they will eventually reach the front and take it. So only count how many students want each kind.
Go through the sandwiches from the top: if nobody wants the current one, everyone left is stuck.

## Approaches

### 1. Only the counts of each preference matter; serve sandwiches from the top while someone still wants the top one

**Complexity.** O(n) time, O(1) space.

<!-- code: count_wishes -->

## The general form

*A process that keeps rotating until something matches: only the counts matter.*

- 1700 Number of Students Unable to Eat Lunch.
- 2073 Time Needed to Buy Tickets.

## Edge cases

- Everyone eats (0).
- Nobody wants the first sandwich (nobody eats).

## Related problems

- 2073.
