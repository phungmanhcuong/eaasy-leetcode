## The task

List the numbers from `lower` to `upper` that do not appear in `nums`, grouped into ranges of consecutive missing numbers.

## Background

**Mark, then scan.** Mark the numbers that appear. Walk from `lower` to `upper`: a missing number starts a range (if none is open), and a present number
(or the end) closes the open range.

## Approaches

### 1. Mark which numbers appear, then walk from lower to upper and turn each run of unmarked numbers into one range

**Complexity.** O(n + V), with `V = upper`.

<!-- code: mark_then_scan -->

## The general form

*Missing ranges: mark what is present, then collect the gaps.*

- 4031 Find All Numbers Disappeared in an Array II.
- 448 Find All Numbers Disappeared in an Array.

## Edge cases

- Nothing missing (empty list).

## Related problems

- 448, 228.
