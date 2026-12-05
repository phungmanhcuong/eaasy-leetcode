## The task

Buy copies of items within a budget. Each bought copy of item `i` can bring one free copy of another item whose factor is a multiple of `factor[i]`,
but each such pair `(i, j)` gives at most one free copy. Return the most copies you can end up with.

## Background

**Copies worth 2 and copies worth 1.** Let `b_i` be the number of other items whose factor is a multiple of `factor[i]`. Buying `c` copies of item `i`
gives `c + min(c, b_i)` items: the first `b_i` copies are each worth 2, later ones are worth 1.

**Which copies to buy.**

- A copy worth 1 is best bought from the cheapest item.
- A copy worth 2 at price `p` beats two cheapest copies only if `p` is at most twice the cheapest price (at exactly twice it is a tie).

So go through items from cheapest to dearest, buying their "worth 2" copies while the price is at most twice the cheapest and money lasts. Then
spend what is left on the cheapest item. A small exchange argument shows that no other mix does better.

## Approaches

### 1. Item i can give at most one free copy per other item with a multiple factor, so its first b_i bought copies are worth 2 and later ones 1; buy 'worth 2' copies from the cheapest item up while one costs at most twice the cheapest price, then spend the rest on the cheapest item at 1 per copy

**Complexity.** O(n log n).

<!-- code: cheap_doubles_first -->

## The general form

*Units worth 1 or 2 each: compare a "2" unit with two of the cheapest "1" units, then buy greedily by price.*

- 3947 Maximum Number of Items From Sale II.
- 3946 Maximum Number of Items From Sale I.

## Edge cases

- No item gives free copies (only the cheapest item is bought).
- A very large budget (the answer still fits in 32 bits: at most 2 · 10⁹).

## Related problems

- 3946.
