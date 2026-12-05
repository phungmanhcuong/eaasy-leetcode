## The task

There are `n` stores and several product types with given quantities. Each store gets at most one product type (any
amount, possibly none). Every item must be given out. Minimise the largest amount any store gets.

## Background

**Binary search the answer.** If every store gets at most `x`, a product with quantity `q` needs `⌈q / x⌉` stores. If
the total is at most `n`, the load `x` works; a bigger `x` also works. So search for the smallest `x` that works.

## Approaches

### 1. Binary search the largest load x; with load x a product of quantity q needs ceil(q / x) stores; x works when the total is at most n

**Complexity.** O(m log max).

<!-- code: search_max_load -->

## The general form

See [problem 875](../0875-koko-eating-bananas/README.md): minimise a maximum by binary searching it and checking with a
greedy count.

- 2064 Minimized Maximum of Products Distributed to Any Store.
- 875 Koko Eating Bananas.
- 1552 Magnetic Force Between Two Balls.

## Edge cases

- One store.
- As many stores as products.

## Related problems

- 875, 1552.
