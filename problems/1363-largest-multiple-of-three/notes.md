## The task

Using some of the given digits (each at most once), form the **largest** number divisible by 3. Return it as
a string (`""` if impossible, and without extra leading zeros).

## Background

**Divisible by 3 ⇔ the digit sum is divisible by 3.** So decide which digits to drop, then write the rest
from largest to smallest.

**Drop as little as possible.** If the digit sum leaves remainder `r` (1 or 2):

- drop **one** digit whose remainder is `r` (the smallest such digit), or, if there is none,
- drop **two** digits whose remainder is `3 − r` (the two smallest), since `2 · (3 − r) ≡ r (mod 3)`.

Keeping more digits always beats keeping bigger ones (a longer number is larger), so dropping one digit is
preferred, and among equal counts the smallest digits go.

**Output.** List the remaining digits from 9 down to 0. If the result starts with 0, it is all zeros: return
`"0"`. If nothing is left, return `""`.

**Related:** 1262 (greatest sum divisible by three: the same remainder reasoning), 179 (largest number).

## Approaches

### 1. Count the digits; if the digit sum leaves remainder r, remove one digit with remainder r or else two with remainder 3 - r (smallest first); print the rest from 9 down

**Complexity.** O(n) time.

<!-- code: remove_digits_by_remainder -->

## The general form

See [problem 1262](../1262-greatest-sum-divisible-by-three/README.md): fix a remainder by removing the
cheapest one or two items.

- 1363 Largest Multiple of Three.
- 1262 Greatest Sum Divisible by Three.
- 179 Largest Number.

## Edge cases

- Only zeros (`"0"`).
- Nothing left after removal (`""`).
- Two digits must be removed.

## Related problems

- 1262, 179.
