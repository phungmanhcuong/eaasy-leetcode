## The task

Split a linked list into `k` consecutive parts whose lengths are **as equal as possible**: sizes differ by at
most one, and earlier parts are never shorter than later ones. Parts may be empty (null) when the list has
fewer than `k` nodes.

## Background

**Distributing n items into k groups as evenly as possible** is a formula worth memorising:

```text
base  = n / k        every group gets this many
extra = n % k        the first `extra` groups get one more
```

For n = 10, k = 3: base 3, extra 1 → sizes 4, 3, 3. For n = 3, k = 5: base 0, extra 3 → sizes 1, 1, 1, 0, 0.
The same arithmetic paginates lists, balances shards and justifies text (problem 68 distributes spaces this
way).

**Two passes.** The list's length is unknown until it is walked: count first, then cut.

**Cutting.** For each part, remember its head, walk `size − 1` steps to its **last** node, save that node's
successor, set its `next` to null, continue from the saved successor. Stopping on the last node of the part
(not one past it) is what makes the cut possible in a singly linked list.

**Empty parts.** When the nodes run out, the remaining entries stay null; the loop must not dereference a null
node (a part of size 0 has no last node).

**In place or copying.** Cutting reuses the nodes and destroys the original list: O(1) extra space besides the
output array. Building new nodes leaves the input intact at O(n) extra memory; which one is right depends on
whether the caller still needs the original.

## Approaches

### 1. Count the nodes; each part gets n / k nodes and the first n % k parts one more; cut the links

**Complexity.** O(n + k) time, O(k) space for the result.

**Choose it when** asked this question.

<!-- code: count_then_cut -->

### 2. The same sizes, building new lists instead of cutting the input

**Complexity.** O(n + k) time, O(n) space.

**Choose it when** the input must not be modified.

<!-- code: copy_into_new_lists -->

## The general form

*Even distribution with quotient and remainder; list surgery by walking to the last node of a segment:*

- 725 Split Linked List in Parts.
- 68 Text Justification (spaces between words: quotient and remainder).
- 61 Rotate List (count, then cut at n − k mod n).
- 25 Reverse Nodes in k-Group, 24 Swap Nodes in Pairs (segments of fixed size).
- 2058, 1721 (positions found by counting).

## Edge cases

- Fewer nodes than parts (trailing nulls); an empty list (all null).
- `k = 1` (the whole list).
- `n` divisible by `k` (all parts equal).

## Related problems

- 61 Rotate List, 328 Odd Even Linked List, 25 Reverse Nodes in k-Group, 86 Partition List.
