## The task

Is `b` written `y` times in a row a substring of `a` written `x` times in a row? `x` and `y` can be 10⁹.

## Background

**Start inside the first copy of `a`.** `a · x` repeats every `|a|` letters, so a match can be shifted to start at an offset `o` below `|a|`. It must
also fit: `o + |b| · y ≤ |a| · x`.

**Check only one combined period.** Letter `t` of `b · y` is `b[t mod |b|]`, and it sits on `a[(o + t) mod |a|]`. That pair of indices repeats every
`lcm(|a|, |b|)` letters (at most 10⁴). So checking that many letters (or fewer, if `b · y` is shorter) is enough.

## Approaches

### 1. Both repeated strings are periodic, so b repeated y times appears in a repeated x times starting at offset o exactly when it matches a's pattern for one combined period (lcm of the two lengths) or its full length if shorter, and it still fits; try every offset o below |a|

**Complexity.** O(|a| · lcm(|a|, |b|)), at most about 10⁶.

<!-- code: check_one_period -->

## The general form

*Matching huge repeated strings: only one period of both patterns needs checking.*

- 4105 Repeated String Match II.
- 686 Repeated String Match.

## Edge cases

- `b · y` longer than `a · x` (false).

## Related problems

- 686, 459.
