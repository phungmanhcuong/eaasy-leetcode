## The task

A string contains the letters of the English words of some digits (`zero` … `nine`), all shuffled together.
Return the digits in ascending order. The input is guaranteed to be valid.

## Background

**The letters are a system of linear equations.** If `c₀ … c₉` are the unknown digit counts, each letter gives
one equation: the number of `o`s is `c₀ + c₁ + c₂ + c₄` (zer**o**, **o**ne, tw**o**, f**o**ur), and so on. The
task is to solve this system, and it is easy because the system is **triangular** when the unknowns are taken
in the right order.

**Start with letters that appear in only one word:**

```text
z → zero (0)     w → two (2)     u → four (4)     x → six (6)     g → eight (8)
```

Their counts give five digits directly. **Then peel:** once those digits are known, other letters become
"unique among the remaining words":

```text
h: three, eight        →  c₃ = h − c₈
f: five, four          →  c₅ = f − c₄
s: seven, six          →  c₇ = s − c₆
o: one, zero, two, four →  c₁ = o − c₀ − c₂ − c₄
i: nine, five, six, eight → c₉ = i − c₅ − c₆ − c₈
```

Ten subtractions, no search.

**Finding such an order** is the whole problem: look for an element that identifies one unknown, account for
it, and repeat on what is left. It is Gaussian elimination by hand, and the same reasoning as a topological
order: resolve what has no remaining dependencies first.

**Why not search?** Trying to remove whole words greedily in an arbitrary order (say `one` first) fails: the
letters o, n, e are shared by many words, and backtracking over the choices is exponential. The identifying
letters make every decision forced.

## Approaches

### 1. Count digits by letters that identify them, in an order that peels the words off

**Complexity.** O(n) to count the letters, O(1) for the rest.

<!-- code: unique_letters -->

## The general form

*Decode a mixture by finding a component with a unique marker, removing it, and repeating:*

- 423 Reconstruct Original Digits from English.
- 1189 Maximum Number of Balloons, 1419 Minimum Number of Frogs Croaking (counts of letters of a known word).
- 2007 Find Original Array From Doubled Array, 954 Array of Doubled Pairs (the smallest element is forced: pair
  it and remove both).
- 1296 Divide Array in Sets of K Consecutive Numbers, 846 Hand of Straights (the smallest remaining card starts
  a group).
- 210 Course Schedule II (the same "no remaining dependency first" order).

## Edge cases

- A single digit word.
- The same digit several times.
- Only digits whose words have no unique letter at first (1, 3, 5, 7, 9).

## Related problems

- 1189 Maximum Number of Balloons, 2007 Find Original Array From Doubled Array, 846 Hand of Straights, 383 Ransom
  Note.
