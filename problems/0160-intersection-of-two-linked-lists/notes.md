## The task

Two singly linked lists may share a common tail: from some node on, they are the **same nodes**. Return the node
where they join, or null if they do not. The lists have no cycles and must not be modified; the follow-up asks
for O(m + n) time and O(1) memory.

## Background

**What "intersection" means.** The lists merge into one: a `Y` shape, never an `X` (a node has only one `next`,
so after the junction everything is shared). The junction is recognised by **identity** of nodes, not by equal
values.

**The difficulty is the unequal lengths.** If both lists were equally long, two pointers advancing together
would arrive at the junction at the same moment. With different lengths one of them is ahead. Everything is
about cancelling that difference.

**Cancel it by measuring.** Count both lengths, advance the pointer of the longer list by the difference, then
walk together. They are now equally far from the end, so they meet exactly at the junction (or both reach null).

**Cancel it without measuring.** Let pointer `a` walk list A and then list B; let `b` walk B and then A. Both
travel the same total distance, `lenA + lenB`, so they reach the **end** together, and therefore they are side
by side on the whole shared tail during their second pass. The first node where they are equal is the junction:

```text
a walks:  (A only) + (shared) + (B only) + [shared ...
b walks:  (B only) + (shared) + (A only) + [shared ...
          the three parts before the bracket have the same total length
```

If the lists do not intersect, both become null after `lenA + lenB` steps at the same time, and the loop ends
with null. The switch must happen when the pointer **is** null (not when its `next` is null); otherwise two
disjoint lists would loop for ever.

This "let each pointer cover both paths so that the totals agree" trick is the same idea as the two-phase
argument of problem 142; in fact, joining the end of one list to its head turns this problem into finding a
cycle's entrance.

## Approaches

### 1. Two pointers that switch lists at the end

**Complexity.** At most `m + n` steps each: O(m + n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: switch_lists -->

### 2. Measure both lists, skip the difference, walk together

**Complexity.** O(m + n) time, O(1) space.

**Choose it when** you want the version whose correctness is obvious; the same alignment idea finds the lowest
common ancestor with parent pointers (1650).

<!-- code: align_by_length -->

### 3. Hash set of the first list's nodes

**Complexity.** O(m + n) time, O(m) space.

**Choose it when** memory is no concern.

<!-- code: hash_set -->

## The general form

*Find where two paths that end in the same place first coincide: align them from the end.*

- 160 Intersection of Two Linked Lists.
- 1650 Lowest Common Ancestor of a Binary Tree III (parent pointers): exactly this problem, upwards.
- 142 Linked List Cycle II: the entrance of a cycle, by equalising distances.
- 1 / 167-style pair problems are *not* this: there values are matched; here positions from the end are.

## Edge cases

- No intersection (lists of equal and of different lengths).
- One list is a suffix of the other (the junction is one list's head).
- The lists are identical.
- Equal values at different nodes before the junction.

## Related problems

- 142 Linked List Cycle II, 1650 Lowest Common Ancestor of a Binary Tree III, 141 Linked List Cycle,
  21 Merge Two Sorted Lists.
