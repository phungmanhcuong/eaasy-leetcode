## The task

Two binary strings `s` and `t` of the same length. You may flip one bit of either (cost `flipCost`), swap two bits inside the same string (cost
`swapCost`), or swap `s[i]` with `t[i]` (cost `crossCost`). Return the least cost to make the strings equal.

## Background

**Only mismatches matter.** Call a mismatch *A* if `s` has 0 there (and `t` has 1), and *B* if `s` has 1.

- An A and a B fix each other with one swap inside `s` (each gets the bit it needs), or two flips.
- Two As: a cross swap at one of them turns it into a B, then a swap fixes the pair; or two flips.
- One leftover mismatch needs a flip.

Pairing A with B is never worse than the other options, so pair as many as possible, then pair the leftovers of one type, then flip the last one.

## Approaches

### 1. Only positions where s and t differ matter: type A (s has 0) and type B (s has 1); an A and a B can be fixed together by one swap inside s (or two flips); two of the same type need a cross swap to turn one into the other type first, then a swap (or two flips); one leftover costs a flip; pair As with Bs first

**Complexity.** O(n).

<!-- code: pair_up_mismatches -->

## The general form

*Fix mismatches with operations that act on pairs: count the mismatch types and price each kind of pair.*

- 3800 Minimum Cost to Make Two Binary Strings Equal.
- 1247 Minimum Swaps to Make Strings Equal.

## Edge cases

- Already equal (0).
- Flips cheaper than swaps.

## Related problems

- 1247.
