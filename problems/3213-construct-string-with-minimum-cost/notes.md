## The task

Build `target` by writing words one after another; word `i` costs `costs[i]` and may be used any number of times. Return the cheapest total
cost, or −1.

## Background

**DP over prefixes.** `best[i]` is the cheapest way to write the first `i` letters. From position `i`, any word that matches the text there
moves us forward.

**Few different lengths.** The words' total length is at most 5 · 10⁴, so there are at most about 300 different word lengths
(1 + 2 + … + 300 is already more than that). Group the words by length, keep the cheapest cost per word, and from each `i` look up the piece
of each length.

## Approaches

### 1. best[i] = cheapest cost to build the first i letters; group the words by length (there are few different lengths) and, from each i, look up the next piece of each length in a map of word -> cheapest cost

**Complexity.** O(n · L) lookups, where `L` is the number of different lengths (each lookup also hashes the piece).

<!-- code: length_groups -->

## The general form

*Build a string from pieces with costs: DP over prefixes; when total length is bounded, there are few different piece lengths.*

- 3213 Construct String with Minimum Cost.
- 139 Word Break.

## Edge cases

- The same word with two costs (keep the cheaper).
- Impossible (−1).

## Related problems

- 139.
