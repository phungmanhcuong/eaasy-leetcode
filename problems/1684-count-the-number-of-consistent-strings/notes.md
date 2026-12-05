## The task

Count the words that use only letters from `allowed`.

## Background

**A set of allowed letters** makes each check O(1). A word counts when all its letters are in the set.

## Approaches

### 1. Put the allowed letters in a set; count words whose letters are all in it

**Complexity.** O(total length of the words).

<!-- code: allowed_set -->

## The general form

*"Only uses these items": a set (or a bitmask of 26 letters).*

- 1684 Count the Number of Consistent Strings.
- 1160 Find Words That Can Be Formed by Characters.

## Edge cases

- Words with repeated letters.

## Related problems

- 1160.
