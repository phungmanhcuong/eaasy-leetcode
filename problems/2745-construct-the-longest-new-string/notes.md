## The task

You have `x` pieces `"AA"`, `y` pieces `"BB"` and `z` pieces `"AB"`. Join some of them so the result never contains
`"AAA"` or `"BBB"`. Return the longest possible length.

## Background

**`"AA"` and `"BB"` must take turns.** Two `"AA"` in a row make `"AAAA"`, and so do `"AA"` then `"AB"`... except that
`"AB"` can follow `"BB"`, and `"AB"` pieces can follow each other (`"ABAB"`). So:

- Use `min(x, y)` of both `"AA"` and `"BB"`, alternating.
- If one kind has more, one extra of it fits at an end.
- All `"AB"` pieces fit in one block (`"BB" "AB" "AB" … "AA"` style).

Every piece adds 2 letters.

## Approaches

### 1. "AB" pieces can all go in a row; "AA" and "BB" must take turns, so use min(x, y) of each, plus one extra if the counts differ; every piece adds 2 letters

**Complexity.** O(1).

<!-- code: count_formula -->

## The general form

*Arranging blocks that cannot repeat: count how many can alternate.*

- 2745 Construct the Longest New String.
- 1405 Longest Happy String.

## Edge cases

- `x = y` (no extra piece).

## Related problems

- 1405.
