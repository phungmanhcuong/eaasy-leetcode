## The task

A *shift* moves the first character of `s` to the end. Decide whether `s` can become `goal` after some number
of shifts.

## Background

**Rotations live inside `s + s`.** Rotating `s` by `k` gives `s[k:] + s[:k]`, which is exactly the window of
length `n` starting at position `k` in the doubled string:

```text
s     = a b c d e
s + s = a b c d e a b c d e
              └───────┘        "cdeab" = rotation by 2
```

Conversely every window of length `n` in `s + s` (starting at 0 … n − 1) is a rotation. Hence

```text
goal is a rotation of s   ⇔   |goal| = |s|  and  goal occurs in s + s
```

The **length check is essential**: without it any substring of `s + s` would be accepted (`"bca"` for
`"abcabc"`).

**Cost.** One substring search over a text of length `2n`. Library searches are typically fast; with KMP
(problem 28) or rolling hashes the bound is O(n) guaranteed.

**Brute force.** Try each of the `n` shifts and compare: O(n²), fine for n ≤ 100. Index arithmetic
`(shift + i) mod n` avoids building the rotated strings.

**The doubling trick** handles circular structures in general: circular arrays (503 next greater element II,
918 maximum circular subarray via other means), necklaces, and the test "is `s` made of a repeated block"
(459: `s` occurs inside `(s + s)` with the first and last characters removed).

## Approaches

### 1. Same length, and goal occurs in s + s

**Complexity.** One substring search on a text of length 2n.

**Choose it when** asked this question.

<!-- code: doubled_string_contains -->

### 2. Compare goal with each of the n rotations

**Complexity.** O(n²) time, O(1) extra space with index arithmetic.

**Choose it when** no library search is allowed and KMP is not wanted.

<!-- code: try_every_rotation -->

## The general form

See [problem 686](../0686-repeated-string-match/README.md): questions about rotated or repeated strings are
answered in two copies.

- 796 Rotate String (`goal` in `s + s`).
- 459 Repeated Substring Pattern (`s` in the trimmed `s + s`).
- 686 Repeated String Match.
- 189 Rotate Array (three reversals), 61 Rotate List.
- 1061-style canonical rotations (smallest rotation: Booth's algorithm).

## Edge cases

- Different lengths (false, even if `goal` occurs in `s + s`).
- Rotation by zero (equal strings).
- Repeated letters (several candidate alignments).
- A reversal (not a rotation in general).

## Related problems

- 459 Repeated Substring Pattern, 686 Repeated String Match, 28, 189 Rotate Array.
