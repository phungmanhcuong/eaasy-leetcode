## The task

A string is *beautiful* if it uses only the first `k` letters and has no palindrome substring of length 2 or more. Given a
beautiful string `s`, return the smallest beautiful string of the same length that is larger than `s`, or `""`.

## Background

**No palindromes at all = no letter equals either of the two letters before it.** Any longer palindrome would contain a
palindrome of length 2 or 3 in its middle, so checking those two is enough.

**Next larger string: change as far right as possible.** Find the rightmost position that can be raised to a bigger letter
that still differs from the two letters before it. Then make everything after it as small as possible: at each place, the
smallest letter that differs from its two predecessors. With `k ≥ 4`… and in general, a valid letter always exists there
when `k ≥ 3`.

## Approaches

### 1. Find the rightmost position that can be raised to a letter (among the first k) differing from the two letters before it; then fill everything after it with the smallest letters that differ from their two predecessors

**Complexity.** O(n) (each position tries at most `k` letters).

<!-- code: bump_from_the_end -->

## The general form

*Next string under rules: raise the rightmost position you can, then fill the rest with the smallest allowed.*

- 2663 Lexicographically Smallest Beautiful String.
- 31 Next Permutation.

## Edge cases

- No larger string exists (`""`).

## Related problems

- 31.
