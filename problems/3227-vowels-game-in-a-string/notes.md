## The task

Alice and Bob take turns removing a substring. Alice must remove one with an **odd** number of vowels, Bob one with an **even** number
(0 is even, but the substring must be non-empty). Whoever cannot move loses. Alice goes first. Does Alice win?

## Background

**No vowels:** Alice cannot move, so she loses.

**Some vowels:**

- If the number of vowels is odd, Alice removes the whole string and wins.
- If it is even, Alice removes a part that leaves exactly one vowel. Bob's part must have an even number of vowels, so it cannot contain
  that vowel. Then Alice removes everything that is left (one vowel: odd) and wins.

So Alice wins whenever there is a vowel.

## Approaches

### 1. With at least one vowel, Alice can always remove a part with an odd number of vowels (all of them, or all but one), leaving Bob nothing useful; with no vowel she cannot move; so Alice wins exactly when there is a vowel

**Complexity.** O(n).

<!-- code: any_vowel -->

## The general form

*Many games have a short answer: find the first move that leaves the other player stuck.*

- 3227 Vowels Game in a String.
- 1025 Divisor Game.

## Edge cases

- No vowels (false).

## Related problems

- 1025.
