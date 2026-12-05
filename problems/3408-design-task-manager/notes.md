## The task

Build a task manager. Each task has a user, an id and a priority. Support adding a task, changing a task's priority, removing a task, and
running the top task: the one with the highest priority (ties: the highest task id). Running a task removes it and returns its user, or −1 if
there are no tasks.

## Background

**A heap with lazy removal.** A heap gives the top task fast, but cannot change or delete an entry in the middle. So:

- maps hold the true current priority and owner of each task;
- every add or edit pushes a new heap entry;
- when running the top task, pop entries until one matches the maps. Old entries (edited or removed tasks) are simply thrown away.

## Approaches

### 1. Keep each task's current priority and owner in maps, and push (priority, taskId) into a max-heap on every add or edit; when taking the top, skip heap entries that no longer match the maps

**Complexity.** O(log n) per call, amortised.

<!-- code: lazy_heap -->

## The general form

*A priority queue with updates and deletes: lazy deletion (push the new version, skip stale ones on pop).*

- 3408 Design Task Manager.
- 2353 Design a Food Rating System.

## Edge cases

- Running the top task when there is none (−1).
- Editing a task back to an old priority.

## Related problems

- 2353.
