## The task

Letters are worth `a = 1, b = 2, …, z = 26`. Return the smallest string (in dictionary order) of length `n`
whose letters add up to `k`.

## Background

**Keep the front letters as small as possible.** The first letter matters most for dictionary order. So put
the "weight" at the **end**: start with all `a`s, then raise letters from the right end, each up to `z`,
until the total reaches `k`.

## Approaches

### 1. Start with all 'a'; then from the right end, raise each letter as much as the remaining value allows (up to 'z')

**Complexity.** O(n).

<!-- code: fill_from_right -->

## The general form

*Smallest string under a sum rule: small letters in front, push the weight to the back.*

- 1663 Smallest String With A Given Numeric Value.
- 1405 Longest Happy String.

## Edge cases

- `k = n` (all `a`).
- `k = 26n` (all `z`).

## Related problems

- 1405.
