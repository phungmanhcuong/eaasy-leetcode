## The task

List all arrangements of the digits 1 … n in ascending (dictionary) order. Return the k-th one, counting from 1.

## Background

**Unranking: from an index to the object.** Stepping through the list k times costs O(k·n), and k can be 9! =
362 880. The list has a regular block structure that lets the k-th entry be computed directly:

```text
n = 4:   1 _ _ _   (6 entries)      each first digit heads a block of (n-1)! = 6 arrangements
         2 _ _ _   (6 entries)
         3 _ _ _   (6 entries)      k = 9 (0-based 8):  8 / 6 = 1  -> second block: first digit 2
         4 _ _ _   (6 entries)                          8 % 6 = 2  -> entry 2 inside that block
```

Inside the block the same question repeats with the remaining digits and blocks of size `(n − 2)!`. So the k-th
arrangement is found by writing `k − 1` in the **factorial number system**:

```text
k − 1 = d₁·(n−1)! + d₂·(n−2)! + … + dₙ₋₁·1! + 0,      0 ≤ dᵢ ≤ n − i
```

and digit `dᵢ` says "take the `dᵢ`-th smallest digit not used yet". This correspondence between numbers and
permutations is called the *Lehmer code*.

**Counting from 0.** The arithmetic (`/` and `%`) works when the first arrangement has index 0; forgetting
`k − 1` shifts every answer by one and breaks at block boundaries (k = 6, n = 4).

## Approaches

### 1. Pick each position by dividing by a factorial

Keep the unused digits in ascending order. For each position: `idx = k / (left − 1)!`, take and remove the digit
at `idx`, continue with `k % (left − 1)!`.

**Complexity.** n positions, each removal from a list is O(n): O(n²) (n ≤ 9). With an order-statistics tree it
would be O(n log n). Space O(n).

**Choose it when** asked this question.

<!-- code: factorial_digits -->

### 2. Apply next-permutation k − 1 times

Start from `1 2 … n` and step with the routine of problem 31.

**Complexity.** O(k · n) in the worst case, up to about 3·10⁶ steps for n = 9. It is the reference
version that the direct method is tested against. LeetCode accepts it, but slowly: 2.6 s in Python, 28 ms in Java.

<!-- code: step_k_times -->

## The general form

*Ranking and unranking combinatorial objects:* when the objects are listed in dictionary order, counting how many
objects start with each prefix gives a number system for them.

- 60 Permutation Sequence: blocks of `(n−1)!`.
- 31 Next Permutation: the successor without the rank.
- 440 K-th Smallest in Lexicographical Order, 386 Lexicographical Numbers: count the numbers under a prefix in a
  10-ary tree.
- 1643 Kth Smallest Instructions: blocks counted by binomial coefficients.
- 2514 Count Anagrams, rank of a word among its anagrams: the ranking direction, with multinomials.

## Edge cases

- k = 1 (identity) and k = n! (reversed).
- k exactly on a block boundary and just after one.
- n = 1.

## Related problems

- 31 Next Permutation, 46 Permutations, 440 K-th Smallest in Lexicographical Order.
