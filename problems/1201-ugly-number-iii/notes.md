## The task

Here an *ugly number* is a positive integer divisible by `a`, `b` **or** `c`. Return the `n`-th one
(`n` up to 10⁹, answer up to 2 · 10⁹).

## Background

**Too many to enumerate; easy to count.** Instead of generating the numbers, answer the reverse question:

```text
count(x) = how many integers in [1, x] are divisible by a, b or c?
```

`count` is non-decreasing in `x`, and the `n`-th ugly number is the **smallest `x` with `count(x) ≥ n`**:
binary search on the answer.

**Counting with inclusion-exclusion.** Multiples of `a` up to `x`: `⌊x / a⌋`. For a union of three sets:

```text
|A ∪ B ∪ C| = |A| + |B| + |C| − |A∩B| − |A∩C| − |B∩C| + |A∩B∩C|
```

A number is divisible by both `a` and `b` iff it is divisible by `lcm(a, b)` (not by `a · b`, unless they
are coprime):

```text
count(x) = x/a + x/b + x/c − x/lcm(a,b) − x/lcm(a,c) − x/lcm(b,c) + x/lcm(a,b,c)
```

**Why the search lands on an ugly number.** The smallest `x` with `count(x) ≥ n` has
`count(x − 1) < n`, so `x` itself is counted: it is divisible by one of the three.

**Overflow.** `lcm` of two numbers up to 2 · 10⁹ needs 64 bits; divide before multiplying
(`x / gcd · y`).

**Do not confuse with 264 (ugly number II)**: there the numbers have *only* the prime factors 2, 3, 5, and
are generated with three pointers or a heap.

**The pattern "k-th element by counting how many are ≤ x"**: 878 (n-th magical number: two divisors), 668
(k-th number in the multiplication table), 378, 719, 2513.

## Approaches

### 1. Binary search the value x; the number of multiples of a, b or c up to x comes from inclusion-exclusion with least common multiples

**Complexity.** O(log(2 · 10⁹)) steps, each O(1).

<!-- code: binary_search_with_inclusion_exclusion -->

## The general form

See [problem 878](../0878-nth-magical-number/README.md): the n-th number with a property, by counting up
to `x`.

- 1201 Ugly Number III (three divisors).
- 878 Nth Magical Number (two divisors).
- 668 Kth Smallest Number in Multiplication Table.
- 2513 Minimize the Maximum of Two Arrays.
- 264 Ugly Number II (a different notion: generation by merging).

## Edge cases

- Equal divisors (the multiples of one number).
- A divisor equal to 1 (every number counts).
- Divisors sharing factors (lcm smaller than the product).
- Large `n` with large coprime divisors (64-bit lcm).

## Related problems

- 878, 668, 264 Ugly Number II.
