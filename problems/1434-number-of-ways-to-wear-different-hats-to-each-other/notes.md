## The task

`n` people (at most 10) and 40 kinds of hats. Each person lists the hats they like. Count the ways to give
every person one hat they like, with no two people wearing the same hat. Answer modulo 10⁹ + 7.

## Background

**Which side goes into the bitmask?** The usual trick is "a bitmask of who is already done". With 40 hats a
mask of hats is far too big (2⁴⁰), but a mask of **people** has only 2¹⁰ = 1024 values. So go through the
**hats** one by one and keep a mask of the people who already have a hat.

**For each hat:** either nobody gets it, or it goes to one person who likes it and has no hat yet.

```text
ways[mask] += ways[mask without p]       for each person p in mask who likes hat h
```

Going through masks from high to low lets us update in place without giving the same hat twice (the same
trick as a 0/1 knapsack with one array).

**The answer** is `ways[all people]`.

**Related bitmask DPs:** 1349 (students in an exam room), 1879, 526 (beautiful arrangement), 1986.

## Approaches

### 1. Go hat by hat (40), keeping a bitmask of which people (at most 10) already have a hat; each hat is skipped or given to one person who likes it

**Complexity.** O(40 · 2ⁿ · n) time, O(2ⁿ) space.

<!-- code: hats_then_people_mask -->

## The general form

*Matching two groups of very different sizes: bitmask over the small group, loop over the large one.*

- 1434 Number of Ways to Wear Different Hats to Each Other.
- 526 Beautiful Arrangement.
- 1879 Minimum XOR Sum of Two Arrays.

## Edge cases

- Impossible assignments (0).
- One person.
- Many people liking the same hats.

## Related problems

- 526, 1879.
