## The task

Each record is an employee name and a time `"HHMM"` on one day. An employee is *high access* if they used the system 3 or more
times within one hour (the first and last access less than 60 minutes apart). Return those employees, in any order.

## Background

**Group, sort, slide.** Collect each employee's times as minutes since midnight and sort them. If any 3 accesses fit in an hour,
then 3 accesses that are next to each other in the sorted list also do. So check every group of 3 neighbours.

**Watch the boundary.** Exactly 60 minutes apart does **not** count.

## Approaches

### 1. Group the times by employee and sort them; an employee is 'high access' if some 3 accesses in a row (after sorting) are less than 60 minutes apart from first to last

**Complexity.** O(n log n).

<!-- code: three_in_an_hour -->

## The general form

*"k events within a time window": sort the times and check each run of k neighbours.*

- 2933 High-Access Employees.
- 1604 Alert Using Same Key-Card Three or More Times in a One Hour Period.

## Edge cases

- Accesses exactly 60 minutes apart (not high access).

## Related problems

- 1604.
