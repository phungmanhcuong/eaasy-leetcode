## The task

A *mountain array* (strictly increasing, then strictly decreasing) is accessible only through `get(index)`
and `length()`, with at most **100 calls** to `get`. Return the smallest index holding `target`, or −1.

## Background

**A mountain is two sorted arrays glued at the peak.** Binary search needs monotonicity, so:

1. **Find the peak** by binary search on the *slope*: compare `a[mid]` with `a[mid + 1]`. If it is still
   rising, the peak is to the right; otherwise it is at `mid` or to the left. (This is 852 / 162.)
2. **Search the ascending part** `[0, peak]` with an ordinary binary search.
3. If not found, **search the descending part** `[peak + 1, n − 1]` with the comparisons reversed.

Searching the left side first yields the **smallest** index when the value occurs on both slopes.

**Counting the probes.** For `n ≤ 10⁴`: the peak search makes about `2 · log₂ n ≈ 28` calls (two per step),
each value search about 14: roughly 56 in total, within the limit of 100. Caching `get` results is a
further optimisation when the limit is tight.

**One search routine for both directions.** A flag `ascending` flips the comparison:
`(value < target) == ascending` means "move right".

**The interface pattern** (data hidden behind an API with a call budget) appears in 702 (search in a sorted
array of unknown size), 278 (first bad version), 374 (guess number), 1533, 843 (guess the word).

## Approaches

### 1. Binary search for the peak, then search the ascending part, then the descending part

**Complexity.** O(log n) calls to `get`, O(1) space.

<!-- code: peak_then_two_searches -->

## The general form

*Binary search on arrays that are monotone in pieces: locate the breakpoint, then search each piece.*

- 1095 Find in Mountain Array.
- 852 Peak Index in a Mountain Array, 162 Find Peak Element.
- 33 Search in Rotated Sorted Array (one pass with case analysis), 153 Find Minimum in Rotated Sorted Array.
- 702 Search in a Sorted Array of Unknown Size.

## Edge cases

- The target at the peak.
- The target on both slopes (the smaller index).
- The target only on the descending slope.
- A target outside the range of values.

## Related problems

- 852, 162 Find Peak Element, 33, 704 Binary Search.
