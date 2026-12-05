## The task

For every strictly increasing subsequence (non-empty), take its gcd. Return the sum of all these gcds, modulo 10⁹ + 7.

## Background

**Count by gcd.** If `exact[d]` is the number of increasing subsequences with gcd exactly `d`, the answer is `Σ d · exact[d]`.

**"Divisible by d" is easier.** Subsequences whose numbers are all multiples of `d` are just increasing subsequences of the multiples of `d`, in array
order. A Fenwick tree over values counts them in one pass (each number extends every subsequence ending with a smaller value).

**From "divisible by d" to "gcd exactly d".** Subtract `exact[m]` for every bigger multiple `m` of `d`, working from large `d` down.

## Approaches

### 1. For each d, count the strictly increasing subsequences made only of multiples of d (a Fenwick tree over values counts them in one pass); subtract the counts of the multiples of d, from large d down, to get the subsequences whose gcd is exactly d; add d times that

**Complexity.** O(V log V + n · divisors · log V).

<!-- code: per_divisor_counts -->

## The general form

*Sum of gcds over many subsets: count "all divisible by d", then turn that into "gcd exactly d" by subtracting multiples.*

- 3671 Sum of Beautiful Subsequences.
- 1819 Number of Different Subsequences GCDs.

## Edge cases

- A decreasing array (only single numbers).

## Related problems

- 1819.
