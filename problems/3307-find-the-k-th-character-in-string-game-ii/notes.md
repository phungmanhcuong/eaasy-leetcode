## The task

Start with `"a"`. Operation `i` appends a copy of the word: unchanged if `operations[i] = 0`, or with every letter moved one step forward if
it is 1. Return the `k`-th letter (`k` up to 10¹⁴).

## Background

**Each operation doubles the word.** After operation `i`, the word has `2^(i+1)` letters. Position `p` (from 0) is in the second half
created by operation `i` exactly when bit `i` of `p` is 1. That half is the first half shifted by `operations[i]`.

**So add up the shifts.** Look at the bits of `k − 1`. For each set bit `i`, add `operations[i]`. The letter is `'a'` moved forward by that total
(mod 26).

## Approaches

### 1. Each operation doubles the word; position k - 1 (from 0) lies in the second half of operation i exactly when bit i of k - 1 is set, and that half is shifted by operations[i]; add those shifts and move forward from 'a'

**Complexity.** O(log k).

<!-- code: bits_of_k -->

## The general form

*Strings built by doubling: trace a position back through the bits of its index.*

- 3307 Find the K-th Character in String Game II.
- 779 K-th Symbol in Grammar.

## Edge cases

- All operations 0 (always `'a'`).

## Related problems

- 3304, 779.
