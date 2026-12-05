## The task

The hash of a string `t` of length `k` is `val(t[0])·p⁰ + val(t[1])·p¹ + … + val(t[k−1])·p^(k−1)`, modulo `m`, with
`val('a') = 1`, …, `val('z') = 26`. Return the first (leftmost) substring of length `k` whose hash equals `hashValue`
(one is guaranteed).

## Background

**Slide the window from right to left.** The first letter has power 0, so adding a letter at the **front** is easy:
multiply the hash by `p` (every letter moves up one power) and add the new letter. The letter that falls off the end
had power `p^k` after the multiplication, so subtract `val · p^k`.

**Why not left to right?** That would need to divide by `p`, and division does not work with modulo unless `p` has an
inverse, which is not guaranteed here.

**Leftmost answer.** Going right to left, keep the last match you see.

## Approaches

### 1. In this hash the first letter has the smallest power, so a window is easy to slide leftwards: multiply by power, add the new first letter, remove the letter that dropped off the end (times power^k); keep the leftmost match

**Complexity.** O(n).

<!-- code: roll_from_right -->

## The general form

See [problem 187](../0187-repeated-dna-sequences/README.md): rolling hashes; slide in the direction that only needs
multiplication.

- 2156 Find Substring With Given Hash Value.
- 187 Repeated DNA Sequences.

## Edge cases

- The answer is the whole string.
- Several matches (the leftmost).

## Related problems

- 187.
