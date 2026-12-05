## The task

Delete as few characters as possible so that no three equal characters stand in a row.

## Background

**Keep at most two of each run.** Build the result; skip a character when the last two kept ones equal it.

## Approaches

### 1. Build the result letter by letter, skipping a letter that would be the third equal one in a row

**Complexity.** O(n).

<!-- code: skip_third -->

## The general form

*Limit run lengths: build and check the end.*

- 1957 Delete Characters to Make Fancy String.
- 1209 Remove All Adjacent Duplicates in String II.

## Edge cases

- Long runs.

## Related problems

- 1209.
