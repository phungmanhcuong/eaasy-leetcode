## The task

Each item is `[type, color, name]`. Count the items whose value for `ruleKey` equals `ruleValue`.

## Background

**Map the key to a column**, then count matches.

## Approaches

### 1. Turn the rule key into a column index (type, color, name) and count items with that value

**Complexity.** O(n).

<!-- code: column_match -->

## The general form

*Filter records by a named field: map the name to a position.*

- 1773 Count Items Matching a Rule.
- 1684 Count the Number of Consistent Strings.

## Edge cases

- No matches (0).

## Related problems

- 1684.
