## The task

Build a graph on distinct positive integers where two numbers are adjacent when they share a common factor
greater than 1. Return the size of the largest connected component.

## Background

**The pairwise graph is too big.** Testing `gcd > 1` for all pairs is O(n²) = 4 · 10⁸ gcds for 2 · 10⁴
numbers.

**Connect through the shared attribute instead.** Two numbers share a factor > 1 iff they share a **prime**
factor. Introduce a node for every prime and join each number to its prime factors: all multiples of `p` are
then in one component through the node `p`. The number of unions is the total number of distinct prime
factors (at most 6 per number below 10⁵).

```text
for x in nums:  for each prime p dividing x:  union(x, p)
answer = largest count of input numbers with the same root
```

Using the integers themselves as node ids (array of size `max + 1`) lets a number and a prime with the same
value share a node, which is harmless: a prime number in the input *is* its own factor node.

**Factorising.** Trial division up to `√x` (≤ 316 here), dividing each found prime out completely; what
remains above 1 is the last prime factor. For many queries a smallest-prime-factor sieve is faster.

**Count numbers, not nodes.** Component sizes must count only input numbers (prime nodes are auxiliary).

**The "attribute node" construction** (items connected to the features they have, instead of to each other)
turns quadratic pair graphs into near-linear ones: 947 (rows and columns), 721 (accounts and e-mails), 1202,
2709 (greatest common divisor traversal, the same problem as a yes/no question), 839.

## Approaches

### 1. Union every number with each of its prime factors; the largest group of numbers sharing a root is the answer

**Complexity.** O(n · √V) for factorisation plus near-constant unions; O(V) space.

<!-- code: union_with_prime_factors -->

## The general form

*Components of items that share attributes: union items with attribute nodes.*

- 952 Largest Component Size by Common Factor (prime factors).
- 2709 Greatest Common Divisor Traversal (is there one component?).
- 721 Accounts Merge (e-mails), 947 Most Stones Removed (rows / columns).
- 1627 Graph Connectivity With Threshold (union multiples of each divisor above the threshold).
- 1998 GCD Sort of an Array.

## Edge cases

- The number 1 (no prime factor: always alone).
- Primes with no multiple in the input.
- Chains (`2–6–15–35`: connected through different primes).
- A single number.

## Related problems

- 2709, 1627, 721 Accounts Merge, 204 Count Primes.
