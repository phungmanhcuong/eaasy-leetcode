## The task

The pattern `p` has exactly one `*`, which matches any run of letters (also none). Does some substring of `s` match `p`?

## Background

**Left part, then right part.** Split `p` at the star. We need the left part somewhere in `s`, and the right part somewhere after it.

**Take the earliest left part.** Finding it as early as possible leaves the most room for the right part, so that is the only place worth trying.

## Approaches

### 1. Split the pattern at the star; find the earliest place the left part appears, then check that the right part appears somewhere after it

**Complexity.** O(n · m).

<!-- code: earliest_then_after -->

## The general form

*One wildcard: match the fixed pieces in order, each as early as possible.*

- 3407 Substring Matching Pattern.
- 44 Wildcard Matching.

## Edge cases

- The star at either end.
- A pattern that is only a star.

## Related problems

- 44.
