## The task

Pick a substring of `s` (maybe empty) and a substring of `t` (maybe empty) and join them, `s`-part first. Return the length of the longest
palindrome you can make.

## Background

**Shape of the answer.** A palindrome made this way is `A + P + B`, where `A` comes from `s`, `B` from `t`, `B` is `A` reversed, and the middle `P`
is a palindrome that lies either in `s` right after `A`, or in `t` right before `B`. (Either `A` and `B` are empty, and the answer lies in one
string alone.)

**Three tables.**

- `match[i][j]`: how many letters `s` read leftwards from `i` matches `t` read rightwards from `j` (that is `A` and `B`).
- The longest palindrome in `s` starting at each index.
- The longest palindrome in `t` ending at each index.

For every matching end pair, the answer candidate is `2 · match + the better middle`.

## Approaches

### 1. The palindrome is A + P + B where B is A reversed (A from s, B from t) and the middle P is a palindrome that sits right after A in s or right before B in t; a table of how long s backwards matches t forwards, plus the longest palindrome starting / ending at each spot, gives every option

**Complexity.** O(n · m + n² + m²).

<!-- code: match_and_middle -->

## The general form

*Palindromes across two strings: match one string backwards against the other, and let a one-string palindrome fill the middle.*

- 3503 Longest Palindrome After Substring Concatenation I.
- 3504 Longest Palindrome After Substring Concatenation II.

## Edge cases

- No shared letters (the best single-string palindrome).

## Related problems

- 3504, 336.
