## The task

Each person has a list of favourite companies (all lists are different). Return, in increasing order, the
indexes of the people whose list is **not** contained in another person's list.

## Background

**Sets make "is contained in" easy.** Turn each list into a set; set A is inside set B when every element of
A is also in B. Check every pair of people. With at most 100 people and 500 companies each, that is fine.

**A speed-up:** compare only with larger lists, or map company names to numbers and use bitsets.

## Approaches

### 1. Turn each list into a set; keep person i if their set is not a subset of anyone else's set

**Complexity.** O(n² · m) for `m` companies per list.

<!-- code: set_subset_check -->

## The general form

*Subset tests between many groups: sets (or bitsets).*

- 1452 People Whose List of Favorite Companies Is Not a Subset of Another List.
- 916 Word Subsets.

## Edge cases

- No list inside another (everyone).
- A chain of nested lists (only the largest).

## Related problems

- 916.
