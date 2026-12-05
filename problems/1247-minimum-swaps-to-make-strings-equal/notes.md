## The task

Two equal-length strings consist of `x` and `y`. A swap exchanges `s1[i]` with `s2[j]` (one character from
each string). Return the minimum number of swaps to make the strings equal, or −1.

## Background

**Only mismatched positions matter, and they come in two kinds:** `xy` (`x` above `y`) and `yx`.

**Two mismatches of the same kind cost one swap.** For positions `i`, `j` that are both `xy`
(`s1 = x x`, `s2 = y y`), swap `s1[i]` with `s2[j]`: the strings become `y x` and `y x`. Equal.

**An `xy` and a `yx` cost two swaps.** First swap the diagonal of one of them to turn it into the other
kind (`xy, yx → yx, yx` after swapping `s1[i]` with `s2[i]`), then one more swap fixes the pair.

**Total.**

```text
pairs of xy: ⌊xy / 2⌋ swaps     pairs of yx: ⌊yx / 2⌋ swaps     leftover (one xy and one yx): 2 swaps
impossible iff xy + yx is odd   (the total count of x across both strings is odd)
```

**Why it is optimal.** One swap can fix at most two mismatches, and only when they are of the same kind;
mismatches of different kinds cannot be fixed together in one step.

**Classifying mismatches and pairing them** is the core of 1347 / 2186 (anagram steps), 2033, 1217 (parity
classes).

## Approaches

### 1. Count positions with (x, y) and with (y, x); two equal mismatches cost one swap, a leftover pair of different kinds costs two

**Complexity.** O(n) time, O(1) space.

<!-- code: count_xy_and_yx -->

## The general form

*Minimum operations by classifying mismatches and pairing cheap ones first.*

- 1247 Minimum Swaps to Make Strings Equal.
- 1217 Minimum Cost to Move Chips to The Same Position.
- 1347 Minimum Number of Steps to Make Two Strings Anagram.
- 2061-style counting.

## Edge cases

- Already equal (0).
- An odd number of mismatches (−1).
- Only one kind of mismatch.
- One `xy` and one `yx` (2).

## Related problems

- 1217, 1347, 1007.
