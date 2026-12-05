## The task

Each key letter has a 2-letter code. `encrypt(word)` replaces every letter by its code (or returns `""` if a letter has
no code). `decrypt(text)` returns how many dictionary words could have been encrypted into `text` (several letters may
share a code, so a text can have many meanings).

## Background

**Do not decrypt backwards.** Trying every meaning of a text would explode, since codes can repeat. But only dictionary
words count. So encrypt every dictionary word once, and count how often each result appears. Then `decrypt` is a single
lookup.

## Approaches

### 1. Encrypt by mapping each letter; for decrypt, do not search backwards: encrypt every dictionary word once and count the results, so a decrypt query is one lookup

**Complexity.** O(dictionary length) to build, O(word length) per call.

<!-- code: count_encrypted_dictionary -->

## The general form

*Many-to-one mappings: go forwards from the allowed answers instead of backwards from the query.*

- 2227 Encrypt and Decrypt Strings.
- 1032 Stream of Characters.

## Edge cases

- A letter with no code (`""`).
- A text no dictionary word maps to (0).

## Related problems

- 1032.
