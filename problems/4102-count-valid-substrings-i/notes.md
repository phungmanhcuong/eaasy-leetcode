## The task

Count the substrings that do not contain `"abc"`.

## Background

**Count by the end.** For a substring ending at `r`, it contains `"abc"` exactly when it starts at or before the start of some `"abc"` that ends by `r`.
So the valid starts are those after the latest such `"abc"` start. Add that count for every `r`.

## Approaches

### 1. A substring ending at r is valid exactly when it starts after the last 'abc' that ends at or before r; add the number of such starts for every r

**Complexity.** O(n).

<!-- code: start_after_last_abc -->

## The general form

*Count substrings avoiding a pattern: for each end, start after the latest full match.*

- 4102 Count Valid Substrings I.
- 1358 Number of Substrings Containing All Three Characters.

## Edge cases

- No `"abc"` at all (every substring counts).

## Related problems

- 1358.
