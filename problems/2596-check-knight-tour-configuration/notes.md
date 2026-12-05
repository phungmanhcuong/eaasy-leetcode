## The task

`grid[r][c]` says at which step a knight visited that cell. Check that this is a valid tour: it starts at the top-left with
step 0, and every next step is a legal knight's move.

## Background

**Find each step's cell, then check neighbours in time.** A knight's move changes one coordinate by 1 and the other by 2,
which is the same as "the two changes multiply to 2".

## Approaches

### 1. Record where each step number sits; the tour must start at the top-left, and each next step must be a knight's move away (one coordinate changes by 1, the other by 2)

**Complexity.** O(n²).

<!-- code: check_moves -->

## The general form

*Validate a path given as step numbers: put the steps in order, check each move.*

- 2596 Check Knight Tour Configuration.
- 935 Knight Dialer.

## Edge cases

- A tour that does not start at the top-left.

## Related problems

- 935.
