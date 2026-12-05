## The task

An operation on `s` follows a fixed recipe (find a descent, swap, reverse the end). Repeat until `s` is sorted.
Return how many operations it takes, modulo 10⁹ + 7.

## Background

**The recipe is "go to the previous permutation".** Each operation turns `s` into the arrangement of its letters
that comes just before it in dictionary order. The sorted string is the very first arrangement. So the answer is
**how many arrangements come before `s`**: its *rank*.

**Counting arrangements that come before `s`.** Go position by position. At position `i`, any arrangement that
keeps `s[0..i−1]` and puts a **smaller** letter at position `i` comes earlier. For each smaller letter that is
still available, count the arrangements of the remaining letters:

```text
(remaining letters)! / (product of (count of each letter)!)
```

(the division removes swaps between equal letters). Add these up, then fix `s[i]` and move on.

**Modulo a prime**, division becomes multiplication by inverse factorials.

**Related:** 60 (permutation sequence: the reverse question), 31 (next permutation), 1643.

## Approaches

### 1. Each operation moves to the previous permutation in sorted order, so the answer is how many arrangements of the letters come before s; count them letter by letter with factorials divided by repeat counts

**Complexity.** O(26 · 26 · n) time, O(n) space.

<!-- code: rank_with_repeats -->

## The general form

*The rank of an arrangement among all arrangements (with repeated items): count, position by position, the
arrangements with a smaller item there.*

- 1830 Minimum Number of Operations to Make String Sorted.
- 60 Permutation Sequence.
- 31 Next Permutation.

## Edge cases

- Already sorted (0).
- Many repeated letters.

## Related problems

- 60, 31.
