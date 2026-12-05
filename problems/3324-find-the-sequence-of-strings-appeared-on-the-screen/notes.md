## The task

A keyboard has two keys: one adds `a` at the end, the other changes the last letter to the next letter. Type `target` with the fewest
presses and return every screen you see along the way.

## Background

**One letter at a time.** For each target letter, add an `a`, then press "next letter" until it is right. Write down the screen after each
press.

## Approaches

### 1. For each letter of the target, press 'add a' once and then 'next letter' until it is right; record the screen after every press

**Complexity.** O(n² · 26) (each screen is copied).

<!-- code: type_it -->

## The general form

*Simulate a simple machine and record each state.*

- 3324 Find the Sequence of Strings Appeared on the Screen.
- 1598 Crawler Log Folder.

## Edge cases

- All letters `a` (one press each).

## Related problems

- 1598.
