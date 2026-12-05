## The task

Run `n` computers at the same time using batteries. A battery powers one computer at a time, but you may move batteries
between computers at any moment (instantly). Return the longest time all `n` computers can run together.

## Background

**Binary search the time `T`.** If all computers can run for `T` minutes, they can also run for less.

**When does `T` work?** All computers together need `n · T` battery-minutes. A battery can never power two computers at
once, so in `T` minutes it can give at most `min(capacity, T)`. If these amounts add up to at least `n · T`, the
batteries can be swapped around to make it work (fill the computers one after another, wrapping around). So the check
is just a sum.

## Approaches

### 1. Binary search the running time T; a battery can give at most min(capacity, T) minutes to the n computers together (it can switch computers but never power two at once); T works when those amounts add up to at least n * T

**Complexity.** O(m log(sum / n)).

<!-- code: search_minutes -->

## The general form

See [problem 875](../0875-koko-eating-bananas/README.md): binary search the answer with a simple counting check.

- 2141 Maximum Running Time of N Computers.
- 875 Koko Eating Bananas.

## Edge cases

- One battery much larger than the rest (it cannot help two computers at once).

## Related problems

- 875.
