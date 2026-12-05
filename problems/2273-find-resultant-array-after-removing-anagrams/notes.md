## The task

Repeatedly delete a word if it is an anagram of the word right before it. Return the final list.

## Background

**Compare with the last kept word.** A word is deleted exactly when it is an anagram of the nearest kept word before
it. Sorted letters make a key that anagrams share.

## Approaches

### 1. Keep a word unless it is an anagram of the last kept word (compare their sorted letters)

**Complexity.** O(n · L log L).

<!-- code: sorted_key -->

## The general form

See [problem 49](../0049-group-anagrams/README.md): sorted letters as the key for anagrams.

- 2273 Find Resultant Array After Removing Anagrams.
- 49 Group Anagrams.

## Edge cases

- Anagrams that are not next to each other (both stay).

## Related problems

- 49.
