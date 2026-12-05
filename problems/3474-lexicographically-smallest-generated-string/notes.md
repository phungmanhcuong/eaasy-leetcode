## The task

`str1` is a list of `T` and `F` rules. Build a word of length `n + m − 1` where, for each `i`, the `m` letters starting at `i` equal `str2` if
`str1[i]` is `T`, and differ from `str2` if it is `F`. Return the smallest such word in dictionary order, or an empty string.

## Background

**`T` rules first.** They fix letters. Write `str2` at every `T` position; if two of them disagree on a letter, there is no answer. Every other
letter starts as `a`, the smallest possible.

**Then break the `F` windows that still match.** Going left to right, if a window for an `F` rule equals `str2`, change one of its free letters
to `b`. Change the last free letter: a change further right keeps the word smaller in dictionary order. If no letter in the window is free, there
is no answer.

## Approaches

### 1. Write str2 at every 'T' position (a clash means no answer) and fill the rest with 'a'; then for each 'F' position whose window still equals str2, change the last free letter of that window to 'b'

**Complexity.** O(n · m).

<!-- code: place_then_break -->

## The general form

*Smallest string under "must match" and "must not match" rules: apply the forced letters, fill the rest with the smallest letter, then fix
violations with the smallest change as far right as possible.*

- 3474 Lexicographically Smallest Generated String.
- 1415 The k-th Lexicographical String of All Happy Strings of Length n.

## Edge cases

- `T` rules that clash.
- An `F` window with every letter forced.

## Related problems

- 1415.
