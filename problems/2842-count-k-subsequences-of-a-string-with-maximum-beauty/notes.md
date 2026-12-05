## The task

A *k-subsequence* uses `k` different letters of `s`, each once. Its *beauty* is the sum of how often each of its letters
appears in `s`. Count the k-subsequences with the largest beauty, modulo 10⁹ + 7.

## Background

**Which letters?** To get the largest beauty, use the `k` letters that appear most often.

**Ties at the cut-off.** Sort the counts from high to low. Let `cut` be the `k`-th count.

- Letters that appear more than `cut` times must be used.
- Among the letters that appear exactly `cut` times, we choose the ones we still need. That gives a binomial coefficient
  `C(tied, need)`.

**Which copy?** A chosen letter that appears `f` times can be any of its `f` copies. Multiply all of these together.

## Approaches

### 1. The best beauty uses the k letters with the highest counts; letters with a count above the cut-off are forced, and among the letters tied at the cut-off we choose how many we still need (a binomial coefficient); each chosen letter can be any of its copies

**Complexity.** O(n).

<!-- code: top_frequencies -->

## The general form

*Count the best choices: greedy picks the values, then count ties with a binomial coefficient.*

- 2842 Count K-Subsequences of a String With Maximum Beauty.
- 1735 Count Ways to Make Array With Product.

## Edge cases

- `k` larger than the number of different letters (0).

## Related problems

- 1735.
