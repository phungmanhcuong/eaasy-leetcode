## The task

All words of a list have the same length `L`. Return every start index in a text where the words of the list,
each used exactly as often as it is listed and in any order, stand one after another without gaps.

## Background

**Change the alphabet.** Because all words have length `L`, a candidate part of the text is a sequence of
*tokens* of `L` characters. Seen as tokens, the question is the classic *"find all windows that are a permutation
of a given multiset"* (438 Find All Anagrams in a String), with words in place of letters.

**Sliding window with counts.** Keep `need` (how often each word is required) and `have` (how often it is in the
window). Moving right adds a token; if that makes `have[w] > need[w]`, shrink from the left until it does not. The
window is an answer when it holds exactly `m` words.

**Offsets.** A token boundary can fall on any of `L` positions modulo `L`. Each residue gives an independent
tokenisation of the text, so the window is run `L` times, once per offset. The offsets are what the plain letter
version does not have, and forgetting them loses answers such as index 1 in `xfoobar…`.

## Approaches

### 1. Sliding window over words, one pass per offset

For each offset, step through the text `L` characters at a time:

- unknown word: no window can include it; clear and restart after it;
- known word: add it; while it is over its quota, remove words from the left;
- window holds `m` words: record `left`.

**Complexity.** Each offset handles about `n / L` tokens, each added and removed once, and cutting a token costs
O(L): O(L · (n / L) · L) = O(n · L) for the windows, plus O(m · L) to count the `m` words once:
O((n + m) · L) in total. Space O(m · L) for the maps.

**Choose it when** asked this question; it is the version that passes comfortably at the limits (n = 10⁴,
5000 words).

<!-- code: window_per_offset -->

### 2. Count the words at every start

For every start index cut `m` tokens and count them, stopping at the first unknown or surplus word.

**Complexity.** O(n · m · L) in the worst case: with a text of 10⁴ equal letters and 5000 one-letter words that
is about 25 million map operations. Whether that passes LeetCode's time limit has not been checked by a submit
(see the verdict in the table above once it is there); it is the reference version for local tests.

**Choose it when** inputs are small; it has no offsets to get wrong.

<!-- code: check_every_start -->

## The general form

*Find all windows whose multiset of tokens equals a target multiset:*

| Problem | Token | Window size |
|---|---|---|
| 438 Find All Anagrams, 567 Permutation in String | one character | fixed: slide by one, compare counts |
| 30 (this one) | a word of length L | fixed in tokens; one pass per offset |
| 76 Minimum Window Substring | one character | variable: must *cover* the target, minimise |

A useful refinement for the fixed-size versions: keep a single number, "how many distinct tokens currently have
exactly the required count", so that "is the window an answer?" is O(1).

## Edge cases

- Repeated words in the list (`["word","good","best","good"]`).
- Answers that overlap, and answers at indices that are not multiples of `L`.
- A text shorter than all words together.
- A word of the text that is not in the list at all.

## Related problems

- 438 Find All Anagrams in a String, 567 Permutation in String, 76 Minimum Window Substring,
  3 Longest Substring Without Repeating Characters.
