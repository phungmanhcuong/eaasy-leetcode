## The task

A binary search tree may contain duplicates (left subtree ≤ node ≤ right subtree). Return all of its **modes**:
the values that occur most often. The follow-up asks for no extra space besides the recursion stack.

## Background

**For any tree: count.** A hash map from value to count, one traversal, then pick the keys with the largest
count. O(n) time, O(n) memory. This ignores that the tree is a BST.

**For a BST: the inorder traversal is sorted, so equal values are adjacent.** Finding the modes of a *sorted
stream* needs no map: compare each value with the previous one and maintain

- `streak`: how many times the current value has appeared in a row;
- `best`: the longest streak so far, and the list of values that achieved it.

When the streak **exceeds** `best`, the old modes are beaten: clear the list and start it with this value. When
it **equals** `best`, append. One pass, and the only state is three variables plus the output.

(The strict O(1)-space answer to the follow-up runs the traversal twice: first to find `best`, then to collect
the values whose streak reaches it, so that not even a temporary list is cleared; with Morris traversal the
recursion stack disappears too.)

**The general lesson.** *Inorder traversal turns a BST problem into a problem on a sorted sequence*, and the
"previous value" variable carried through the traversal is the tool: problem 98 (validate: each value greater
than the previous), 530 (minimum difference of neighbours), 230 (k-th smallest: count), 99 (find two swapped
values).

## Approaches

### 1. Inorder traversal: equal values are adjacent; track the current streak and the best one

**Complexity.** O(n) time; O(h) for the recursion, O(1) besides it and the output.

**Choose it when** the follow-up is asked, or simply to use the BST property.

<!-- code: inorder_streaks -->

### 2. Count every value in a hash map

**Complexity.** O(n) time and space.

**Choose it when** the tree is not a search tree, or as the first version.

<!-- code: count_map -->

## The general form

*Process a BST as the sorted sequence of its inorder traversal, keeping the previous value:*

| Problem | What is done with (previous, current) |
|---|---|
| 98 Validate Binary Search Tree | check previous < current |
| 530 / 783 Minimum Absolute Difference in BST | minimise current − previous |
| 501 Find Mode in Binary Search Tree | run lengths of equal values |
| 230 Kth Smallest Element in a BST | count up to k |
| 99 Recover Binary Search Tree | find the two places where the order breaks |
| 538 Convert BST to Greater Tree | reverse inorder with a running sum |

## Edge cases

- A single node.
- All values different (every value is a mode).
- Several values tied for the highest count.
- A longer streak appearing after shorter ones were recorded (clear the list).

## Related problems

- 98 Validate Binary Search Tree, 530 Minimum Absolute Difference in BST, 230 Kth Smallest Element in a BST, 169
  Majority Element.
