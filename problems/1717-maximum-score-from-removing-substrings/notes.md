## The task

Remove the substring `"ab"` (worth `x` points) or `"ba"` (worth `y` points) from `s`, as many times as you like.
Return the most points.

## Background

**Remove the more valuable pair as often as possible first.** Each `a` and `b` can only be used once. Taking a
cheap pair can never let you take more of the expensive ones later; so grab every expensive pair first, then
the cheap ones from what is left.

**A stack removes all pairs in one pass**, including pairs that only form after something in between is
removed (as in [problem 1047](../1047-remove-all-adjacent-duplicates-in-string/README.md)).

## Approaches

### 1. Remove the more valuable pair ('ab' or 'ba') everywhere first with a stack, then remove the other pair from what is left

**Complexity.** O(n) time and space.

<!-- code: better_pair_first -->

## The general form

*Two kinds of removals competing for the same items: take the more valuable kind first, with a stack.*

- 1717 Maximum Score From Removing Substrings.
- 1047 Remove All Adjacent Duplicates In String.

## Edge cases

- Equal values.
- Other letters splitting the string into parts.

## Related problems

- 1047.
