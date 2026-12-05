## The task

A coordinate pair such as `(1, 3)` or `(2, 0.5)` had its comma, space and decimal points removed, giving a
string like `"(13)"` or `"(205)"`. Return every pair it could have been. The original numbers had no
superfluous zeros: no `00`, `0.0`, `001`, `1.0`, `.1`.

## Background

**Two independent choices: where the comma was, and where each decimal point was.**

1. **Split** the digit string into a non-empty left part and a non-empty right part: `n − 1` positions.
2. For each part, list every valid way to **read it as one number**: as an integer, or with a decimal point at
   one of its inner positions.
3. Combine each left reading with each right reading (a Cartesian product).

**The validity rules, isolated in one function.** For a block of digits `d`:

| Reading | Valid when |
|---|---|
| integer `d` | `d` is a single digit, or does not start with `0` |
| `whole.frac` | `whole` is `"0"` or does not start with `0`, **and** `frac` does not end with `0` |

That is: no leading zeros before the point (except the lone 0), no trailing zeros after it. Everything else
follows: `"00"` has no reading at all, `"010"` has none, `"001"` only `0.01`, `"100"` only `100`.

**Design note.** The whole problem is "enumerate, then filter by rules". Writing the rules as one small,
separately testable function (`readings`) keeps the enumeration trivial; mixing validity checks into the split
loops is where solutions go wrong.

**Size.** At most 10 digits: 9 splits × up to 10 readings per side: a few hundred candidates.

## Approaches

### 1. Try every split into two parts; for each part list the valid ways to write it with or without a decimal point

**Complexity.** O(n³) character operations overall.

<!-- code: split_and_place_decimal -->

## The general form

*Restore punctuation: enumerate the positions, validate each piece.*

- 816 Ambiguous Coordinates (one comma, optional decimal points).
- 93 Restore IP Addresses (three dots; each piece 0-255 without leading zeros).
- 842 Split Array into Fibonacci Sequence, 306 Additive Number (cuts constrained by sums).
- 91 Decode Ways (count the valid splittings: DP).
- 282 Expression Add Operators (operators instead of separators).

## Edge cases

- Blocks with leading zeros (only `0.xxx` may be valid).
- Blocks with trailing zeros (no decimal point possible).
- Blocks such as `00` or `000` (no reading: the whole split is discarded).
- Two digits (one split, integers only).

## Related problems

- 93 Restore IP Addresses, 842 Split Array into Fibonacci Sequence, 65 Valid Number.
