## The task

Houses and heaters stand at positions on a line. All heaters get the same radius. Return the smallest radius
with which every house is within reach of at least one heater.

## Background

**The answer has a simple formula.** A house is covered when its **nearest** heater is within the radius, so the
radius must be at least each house's distance to its nearest heater, and the largest of these is enough:

```text
radius = max over houses of ( min over heaters of |house − heater| )
```

"Minimise the maximum" could be attacked by binary search on the radius (as in problem 410), but here the
max-of-min can be computed directly; the only work is **finding the nearest heater for each house** quickly.

**Binary search.** Sort the heaters. For a house, find the first heater at or to its right (lower bound); the
nearest heater is that one or the one just before it. Compare the two distances, taking care when one of them
does not exist (the house lies beyond the last heater or before the first).

**Two pointers.** Sort both arrays. As the houses are visited from left to right, the index of the nearest
heater **never decreases**, so one pointer sweeps the heaters once. Advance it while the next heater is at least
as close as the current one (`<=`, not `<`: with duplicate heater positions a strict test would get stuck in
front of the duplicates).

**"Nearest on a sorted line"** is the recurring primitive: lower bound, then compare the two neighbours.

## Approaches

### 1. Sort the heaters; for each house binary search the nearest heater

**Complexity.** O(n log n) to sort the heaters and O(m log n) for the houses.

**Choose it when** asked this question; the houses need not be sorted.

<!-- code: binary_search_nearest -->

### 2. Sort both; advance the heater pointer while the next heater is at least as close

**Complexity.** O(m log m + n log n) for the sorts, then one linear sweep.

**Choose it when** both lists are (or can cheaply be) sorted.

<!-- code: two_pointers -->

## The general form

See the "nearest key" list in [problem 436](../0436-find-right-interval/README.md). *For each query point, the
closest element of a sorted set:*

- 475 Heaters (nearest on either side).
- 658 Find K Closest Elements (a window around the lower bound).
- 1818 Minimum Absolute Sum Difference (best replacement = nearest value in a sorted copy).
- 2070 / 2389 (offline queries on a sorted array).
- 1385 Find the Distance Value Between Two Arrays (is anything within d?).

## Edge cases

- A house at a heater's position (distance 0).
- Houses beyond the first or last heater (only one neighbour exists).
- Duplicate heater positions.
- Unsorted inputs; positions up to 10⁹.

## Related problems

- 436 Find Right Interval, 658 Find K Closest Elements, 1818, 410 Split Array Largest Sum.
