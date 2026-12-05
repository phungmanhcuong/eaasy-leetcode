## The task

Design a system of numbered boxes: `change(index, number)` puts `number` into box `index` (replacing what was there);
`find(number)` returns the smallest box index holding `number`, or −1.

## Background

**Two maps.** One from box index to its number. One from each number to the box indexes holding it, kept sorted, so the
smallest is quick to read.

- Java: a `TreeSet` per number; `change` removes the index from the old number's set and adds it to the new one.
- Python: a min-heap per number with *lazy deletion*: `change` only pushes; `find` throws away heap tops whose box no
  longer holds that number.

## Approaches

### 1. Keep index -> number, and for each number the set of its indexes in sorted order; change moves an index from one set to another; find reads the smallest index of the number's set

**Complexity.** O(log n) per call (amortised for the heaps).

<!-- code: sorted_indexes -->

## The general form

*"Smallest key with a given value" under updates: a sorted set per value, or heaps with lazy deletion.*

- 2349 Design a Number Container System.
- 2034 Stock Price Fluctuation.

## Edge cases

- Changing a box to the number it already holds.
- A number that was moved away from every box.

## Related problems

- 2034.
