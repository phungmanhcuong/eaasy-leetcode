## The task

Using each character of `text` at most once, how many copies of the word `"balloon"` can be formed?

## Background

**A bottleneck computation.** One copy needs `b:1, a:1, l:2, o:2, n:1`. With `have[c]` copies of letter `c`
available, letter `c` alone allows `have[c] / need[c]` copies (integer division); the scarcest letter
limits the total:

```text
answer = min over the letters of the word of  have[c] // need[c]
```

**General version.** For any target word, count its letters once and take the minimum quotient: 2287
(rearrange characters to make the target string) is exactly this with an arbitrary target.

**Related containment tests** (see [problem 1160](../1160-find-words-that-can-be-formed-by-characters/README.md)):
"can it be formed once?" is `have[c] ≥ need[c]` for all `c`; "how many times?" is the minimum quotient.

## Approaches

### 1. Count the letters; the number of words is limited by the scarcest letter relative to its need

**Complexity.** O(n) time, O(1) space.

<!-- code: count_and_divide -->

## The general form

*How many copies of a recipe can be made from a stock: minimum of stock / requirement.*

- 1189 Maximum Number of Balloons.
- 2287 Rearrange Characters to Make Target String.
- 1160 Find Words That Can Be Formed by Characters, 383 Ransom Note.
- 1897 Redistribute Characters to Make All Strings Equal (divisibility of counts).

## Edge cases

- A missing letter (0).
- An odd number of `l` or `o` (the half is rounded down).
- Many of the single letters but few of the doubled ones.

## Related problems

- 2287, 383 Ransom Note, 1160.
