## The task

Each entry is `"count domain"`. A visit to `discuss.leetcode.com` is also a visit to its parent domains
`leetcode.com` and `com`. Return the total number of visits of every domain that occurs, as `"count domain"`
strings in any order.

## Background

**Aggregate into a hash map keyed by domain.** For every entry, add its count to the domain and to each
**suffix that begins right after a dot**:

```text
discuss.leetcode.com  →  discuss.leetcode.com,  leetcode.com,  com
```

Two ways to enumerate the suffixes: split on `.` and re-join the tails, or scan for dots and take the
substring after each one (no re-joining).

**Parsing.** Split the entry once at the space into the count and the domain. The count is added, not set: the
same domain can appear in several entries, and a parent receives the visits of all its children.

**Output.** Any order; format each pair back as `"count domain"`.

This is the smallest example of a **roll-up along a hierarchy**: values recorded at the leaves are summed into
every ancestor. With many entries and deep hierarchies the same is done with a trie that carries a sum per
node (677 Map Sum Pairs) or a tree DP (subtree sums, 508).

## Approaches

### 1. Add each count to the full domain and to every suffix that starts after a dot

**Complexity.** O(total characters) time and space (domains have at most three parts here).

<!-- code: count_every_suffix -->

## The general form

*Sum values into every ancestor of a hierarchical key:*

- 811 Subdomain Visit Count (dotted names).
- 677 Map Sum Pairs (prefixes in a trie).
- 508 Most Frequent Subtree Sum, 1519 Number of Nodes in the Sub-Tree With the Same Label (subtree roll-ups).
- 609 Find Duplicate File in System, 588 Design In-Memory File System (paths).
- 1418 Display Table of Food Orders (group and count).

## Edge cases

- The same domain in several entries (counts add up).
- A parent domain listed explicitly as well as through a child.
- Different top-level domains.

## Related problems

- 677 Map Sum Pairs, 609 Find Duplicate File in System, 49 Group Anagrams.
