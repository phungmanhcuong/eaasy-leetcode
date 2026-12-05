## The task

While two neighbouring numbers share a factor (their gcd is more than 1), replace them with their least common
multiple. Return the final array (it does not depend on the order of merges).

## Background

**A stack handles the chain reactions.** Push each number. A merge creates a bigger number that may now share a factor
with the number before it, so keep merging with the top of the stack until the top two have nothing in common.

**LCM** = `a / gcd(a, b) · b` (dividing first keeps the numbers small).

## Approaches

### 1. Push numbers onto a stack; after each push, while the top two share a factor (gcd > 1), replace them with their LCM

**Complexity.** O(n log max).

<!-- code: merge_on_stack -->

## The general form

See [problem 1047](../1047-remove-all-adjacent-duplicates-in-string/README.md): neighbours that merge or vanish, with
chain reactions: a stack.

- 2197 Replace Non-Coprime Numbers in Array.
- 1047 Remove All Adjacent Duplicates In String.
- 735 Asteroid Collision.

## Edge cases

- A merge that reaches back several numbers.
- 1s (coprime with everything).

## Related problems

- 1047, 735.
