## The task

One operation adds or subtracts 2. Make every number a positive palindrome (each may become a different one). Return the fewest operations.

## Background

**Parity stays.** Steps of 2 never change whether a number is odd or even, so each number must reach the nearest positive palindrome with its own
parity. A palindrome's last digit is its first digit, so its parity is the parity of its first digit.

**Where can the nearest one be?** Sorted palindromes of one length come in blocks, one block per first digit, and inside a block the first half grows
step by step. So the nearest one with the right parity is either:

- built from `x`'s own first half or a neighbour of it (same block as `x`), or
- the first or last palindrome of some block (another first digit), possibly with one digit fewer or more.

Try all of these (about 60 numbers) and keep the closest with the right parity.

## Approaches

### 1. Steps of 2 keep the parity, so each number must reach the nearest positive palindrome with the same parity; a palindrome's parity is its first digit's, so the candidates are the palindromes from the number's own first half (and its neighbours), plus the first and last palindrome for every first digit and nearby length; take the closest one with the right parity

**Complexity.** O(n · 60 · digits).

<!-- code: nearest_same_parity_palindrome -->

## The general form

*Nearest palindrome: build candidates from the first half and its neighbours, plus the edges of each block.*

- 4053 Minimum Operations to Make Every Element Palindromic.
- 564 Find the Closest Palindrome.

## Edge cases

- A first digit with the wrong parity (the answer jumps to a neighbouring block).
- Already a palindrome (0).

## Related problems

- 564.
