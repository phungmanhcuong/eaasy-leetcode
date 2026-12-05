## The task

Using letters of `s` (each at most once), how many copies of `target` can you build?

## Background

**The scarcest letter decides.** For each letter of `target`, `s` has enough for `count in s / count in target` copies.
The smallest of these is the answer, as in [problem 1189](../1189-maximum-number-of-balloons/README.md).

## Approaches

### 1. Count letters in both strings; each letter of target allows count_in_s / count_in_target copies; the answer is the smallest of those

**Complexity.** O(n + m).

<!-- code: limit_by_letter -->

## The general form

See [problem 1189](../1189-maximum-number-of-balloons/README.md): how many copies can be built = the minimum over parts
of (available / needed).

- 2287 Rearrange Characters to Make Target String.
- 1189 Maximum Number of Balloons.

## Edge cases

- A letter that `target` needs several times.

## Related problems

- 1189.
