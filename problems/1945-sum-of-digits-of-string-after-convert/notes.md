## The task

Replace each letter by its position in the alphabet (`a = 1`, … `z = 26`) and join the numbers. Then, `k` times,
replace the number by the sum of its digits. Return the result.

## Background

**Just do it.** The joined number can be long, so treat it as digits rather than as one integer.

## Approaches

### 1. Write each letter's position, add the digits, then repeat the digit sum k - 1 more times

**Complexity.** O(n + k).

<!-- code: convert_then_sum -->

## The general form

*Digit sums: repeated "add the digits".*

- 1945 Sum of Digits of String After Convert.
- 258 Add Digits.

## Edge cases

- `k = 1`.

## Related problems

- 258.
