## The task

Count how many times the digit 1 appears in all the non-negative integers from 0 to `n` (n up to 10⁹).

## Background

**Count by position, not by number.** Going through a billion numbers is too slow. Turn the double sum around:
instead of "for each number, count its ones", ask "**for each decimal place, in how many numbers does that place
show a 1?**" and add the places up. Swapping the order of counting is one of the most useful tricks in
combinatorics.

**One place at a time.** Take the tens place and `n = 3141`. As numbers count up from 0, the tens digit cycles
`0…9` once every 100 numbers, and it is 1 for a block of 10 consecutive numbers (`10–19`, `110–119`, …). Split
`n` around the place:

```text
n = 3141,  place = 10:    higher = 31,  digit = 4,  lower = 1
```

- `higher` complete cycles have passed: `31 × 10` ones.
- In the current, unfinished cycle (numbers `3100 … 3141`):
  - `digit > 1`: the whole block `3110–3119` is included: `+ 10`;
  - `digit == 1`: the block is started: `+ lower + 1` numbers;
  - `digit == 0`: the block has not been reached: `+ 0`.

Summing this over all places gives the answer in O(number of digits).

**The general tool: digit DP.** Many "count numbers up to n with a property of their digits" problems do not
have such a neat formula. The uniform method builds the numbers digit by digit from the left with a flag:

- **tight** = the digits chosen so far equal the prefix of `n`. Then the next digit may be at most `n`'s digit;
  otherwise any digit 0–9 is allowed.

Once the prefix is strictly below `n`'s prefix, the remaining positions are free and the sub-count depends only
on `(position, state)`: that is what gets memoised. Here the state is the number of ones chosen so far.
Leading zeros are harmless for this problem (a zero is not a one); for other properties a "number has started"
flag is added.

## Approaches

### 1. Count, for each decimal place, how often it shows a 1

**Complexity.** One step per digit: O(log₁₀ n). Intermediate products need 64 bits.

**Choose it when** asked this question.

<!-- code: by_position -->

### 2. Digit DP: walk the digits with a "still tight" flag

**Complexity.** States: position × ones so far × tight, 10 choices each: about 10 · 10 · 2 · 10 steps.

**Choose it when** the property is more complicated than "count one digit"; this is the template to learn.

<!-- code: digit_dp -->

### 3. Count the ones of every number

**Complexity.** O(n log n): fine up to a few million, far too slow at the limit (marked slow). The reference
version for the other two.

<!-- code: brute_force -->

## The general form

*Count the numbers in [0, n] whose digits satisfy a rule:* digit DP over (position, small state, tight).

| Problem | State besides position and tight |
|---|---|
| 233 Number of Digit One | ones so far (or use the formula) |
| 357 Count Numbers with Unique Digits, 2376 Count Special Integers | the set of digits used (a bitmask) |
| 902 Numbers At Most N Given Digit Set | none |
| 600 Non-negative Integers without Consecutive Ones | the previous bit |
| 1012 Numbers With Repeated Digits | the set of digits used |
| 2719 Count of Integers (digit sum in a range) | the digit sum so far |
| 172 Factorial Trailing Zeroes | (the same "count by multiples" swap for prime factors) |

For a range `[a, b]`, compute `f(b) − f(a − 1)`.

## Edge cases

- n = 0.
- Places where `n` has the digit 0, 1 or a larger one (the three cases of the formula).
- Powers of ten and numbers like 999… and 111….
- The upper limit (overflow of intermediate values in 32 bits).

## Related problems

- 172 Factorial Trailing Zeroes, 357 Count Numbers with Unique Digits, 902 Numbers At Most N Given Digit Set,
  600 Non-negative Integers without Consecutive Ones.
