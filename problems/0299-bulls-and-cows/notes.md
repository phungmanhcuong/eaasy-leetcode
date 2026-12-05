## The task

In the game Bulls and Cows, a guess is compared with a secret number of the same length. A **bull** is a digit
in the right position; a **cow** is a digit of the guess that occurs in the secret but in another position, where
each digit of the secret can be matched at most once. Return the hint as `"xAyB"` (x bulls, y cows).

## Background

**Two kinds of match with different rules.** Bulls are positional: compare index by index. Cows ignore
positions: they are about **how many** of each digit the two strings have in common among the positions that are
not bulls. Positions matter for the first count and only multiplicities for the second, so the problem is a
position scan plus a **multiset intersection**.

**Counting the cows.** After removing the bull positions, let `a[d]` and `b[d]` be the number of copies of digit
`d` left in the secret and in the guess. Each leftover copy in the guess can be paired with one leftover copy in
the secret, so digit `d` contributes

```text
min(a[d], b[d])        cows = Σ over the ten digits
```

The `min` is the rule "a secret digit is matched at most once": three 1s in the guess against one unmatched 1
in the secret give one cow, not three. Counting "is this guess digit somewhere in the secret?" without
multiplicities is the classic wrong answer.

An equivalent formulation: the total number of common digits, bulls included, is `Σ min(count in secret, count
in guess)` over the whole strings; subtract the bulls. (In Python, `Counter & Counter` is exactly this multiset
intersection.)

**One pass.** A single array of ten balances can replace the two count arrays: `+1` for an unmatched secret
digit, `−1` for an unmatched guess digit. When a secret digit arrives and its balance is negative, a guess digit
was waiting for it: a cow; and symmetrically. This "debts and credits" bookkeeping pairs items greedily as they
appear and is a handy pattern for matching two streams.

## Approaches

### 1. Count unmatched digits on both sides; cows = sum of the minima

**Complexity.** O(n) time; two arrays of size 10.

**Choose it when** asked this question.

<!-- code: counts_min -->

### 2. One pass with a balance per digit

**Complexity.** O(n) time; one array of size 10.

**Choose it when** the follow-up asks for a single pass.

<!-- code: one_pass_balance -->

## The general form

*Count how much two multisets have in common:* `Σ min(count₁, count₂)`.

- 299 Bulls and Cows (after setting aside the positional matches).
- 350 Intersection of Two Arrays II (list the common elements with multiplicity).
- 383 Ransom Note, 1160 (is one multiset contained in the other: `count₁ ≤ count₂` everywhere).
- 1002 Find Common Characters (intersection over many strings: the minimum over all of them).
- 242 Valid Anagram (the multisets are equal).

## Edge cases

- Repeated digits on either side (the `min` rule).
- A digit that is a bull in one position and occurs again elsewhere.
- No match at all; all bulls.

## Related problems

- 350 Intersection of Two Arrays II, 242 Valid Anagram, 383 Ransom Note, 1002 Find Common Characters.
