## The task

Count the different arrangements of the digits of `num` where the digits at even positions add up to the same as those at odd positions.
Answer modulo 10⁹ + 7.

## Background

**Split the digits first, arrange later.** Decide how many copies of each digit go to the even positions (the rest go to the odd
positions). For one split with `kₐ` copies of digit `d` at even positions and `cₐ − kₐ` at odd positions, the number of different
arrangements is

```text
evens! / (k_0! k_1! ... k_9!)  ×  odds! / ((c_0 - k_0)! ... (c_9 - k_9)!)
```

**DP over digits.** Go through digits 0 to 9. Track how many even positions are filled and their digit sum, and multiply in
`1 / (k! (c − k)!)` for each choice. At the end, the split must fill all even positions and reach exactly half the total sum. Multiply by
`evens! · odds!`. If the total is odd, the answer is 0.

## Approaches

### 1. Decide how many copies of each digit go to the even positions; a DP over digits tracks how many even positions are used and their digit sum, weighting each choice by 1 / (k! (c - k)!); the answer is evens! * odds! times the weight for a half-sum split

**Complexity.** About O(10 · n · S · c) for digit sum `S`.

<!-- code: split_digits_dp -->

## The general form

*Count distinct arrangements with a condition on two groups: choose counts per group with a DP, use multinomial weights.*

- 3343 Count Number of Balanced Permutations.
- 3340 Check Balanced String.

## Edge cases

- Odd total (0).

## Related problems

- 3340.
