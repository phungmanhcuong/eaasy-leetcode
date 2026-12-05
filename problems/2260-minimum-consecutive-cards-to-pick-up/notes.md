## The task

Return the fewest consecutive cards you must pick up to get two cards with the same value, or −1.

## Background

**Only the closest earlier copy matters.** When a value shows up again, the shortest run ending here starts at its
previous position. Remember the latest index of each value.

## Approaches

### 1. Remember where each value was last seen; when it appears again, the cards from there to here contain a pair; keep the shortest

**Complexity.** O(n).

<!-- code: last_seen -->

## The general form

*Closest repeat: remember the last index of each value.*

- 2260 Minimum Consecutive Cards to Pick Up.
- 219 Contains Duplicate II.

## Edge cases

- No repeats (−1).

## Related problems

- 219.
