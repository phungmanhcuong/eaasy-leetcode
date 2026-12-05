## The task

Two words are linked if their first `k` letters match. Count the groups of at least two linked words. Words shorter than `k` are ignored.

## Background

**Group by prefix.** Words with the same first `k` letters form one group. Count words per prefix; a prefix with two or more words is one group.

## Approaches

### 1. Words with the same first k letters form one group; count the words per prefix (skipping words shorter than k) and count the prefixes shared by at least two words

**Complexity.** O(n · k).

<!-- code: count_prefixes -->

## The general form

*"Connected when keys match": group by the key and count.*

- 3839 Number of Prefix Connected Groups.
- 49 Group Anagrams.

## Edge cases

- Duplicate words (they count separately).
- Words shorter than `k`.

## Related problems

- 49.
