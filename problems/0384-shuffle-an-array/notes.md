## The task

Design a class around an integer array with `shuffle()`, which returns a random arrangement such that **all
`n!` permutations are equally likely**, and `reset()`, which returns the original array.

## Background

**The Fisher-Yates shuffle** (Knuth shuffle). Fill the positions from left to right; position `i` receives an
element chosen uniformly from those **not yet placed**:

```text
for i = 0 … n−2:
    j = random index in [i, n−1]          (i itself is allowed)
    swap a[i], a[j]
```

**Why it is uniform.** A particular permutation arises from exactly one sequence of choices: the right element
for position 0 (probability `1/n`), then the right one among the remaining `n − 1` (probability `1/(n−1)`), and
so on. The product is `1/n!` for every permutation. Equivalently: the algorithm makes `n · (n−1) · … · 1 = n!`
equally likely sequences of choices, one per permutation.

**The classic mistake.** Choosing `j` from the **whole** range `[0, n−1]` at every step looks harmless and is
biased: it makes `nⁿ` equally likely sequences of choices, and `nⁿ` is not a multiple of `n!` (for n = 3: 27
sequences for 6 permutations), so the permutations cannot all have the same probability. Some orders come out
with probability 4/27 and others with 5/27. The range **must shrink**.

Two further details: `j = i` must be possible (otherwise no element can stay in place and the identity
permutation is never produced), and the random index must be an unbiased integer in the range (`nextInt(k)`,
`randrange`), not a rounded floating-point product.

**Random keys.** Attach an independent random real number to every element and sort by it: the order of `n`
independent continuous random values is a uniformly random permutation (ties have negligible probability). It
costs O(n log n) and is the usual way to shuffle in SQL or in a distributed system; by contrast, "sort with a
random comparator" is **not** uniform and may even break the sort.

**Design.** Keep an untouched copy of the original; `reset` returns a copy of it; `shuffle` works on a fresh
copy so that the stored original never changes.

## Approaches

### 1. Fisher-Yates: position i receives a random element from positions i..n-1

**Complexity.** O(n) per shuffle, O(n) memory for the copy.

**Choose it when** asked this question.

<!-- code: fisher_yates -->

### 2. Give every element a random key and sort by the keys

**Complexity.** O(n log n) per shuffle.

**Choose it when** elements cannot be swapped in place, or the shuffle is expressed as a sort (databases).

<!-- code: random_keys -->

## The general form

*Exact uniformity from a random source: count the equally likely outcomes.*

- 384 Shuffle an Array (n! outcomes from n·(n−1)·…·1 choices).
- 382 Linked List Random Node, 398 Random Pick Index (reservoir sampling: the inside-out form of the same
  shuffle).
- 470 Implement Rand10() Using Rand7(), 478 Generate Random Point in a Circle (rejection sampling).
- 519 Random Flip Matrix, 710 Random Pick with Blacklist (a partial Fisher-Yates over a virtual array).
- 528 Random Pick with Weight (non-uniform on purpose: prefix sums).

## Edge cases

- One element (nothing to do).
- `reset` after several shuffles (the original must be intact).
- The identity permutation must be a possible result.

## Related problems

- 382 Linked List Random Node, 398 Random Pick Index, 470 Implement Rand10() Using Rand7(), 519.
