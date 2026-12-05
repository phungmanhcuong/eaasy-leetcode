## The task

A string consists of words separated by spaces, possibly with extra spaces anywhere. Return the length of the
last word. At least one word exists.

## Background

**Start where the answer is.** The last word is at the end, so scan from the end: skip the trailing spaces, then
count until the next space or the start of the string. Nothing before the last word is read. Choosing the scan
direction by where the answer lies is the same thought as in problem 31 (next permutation) and 66 (plus one).

**Two phases, one index.** "Skip a run of X, then consume a run of Y" is the smallest possible parser (compare
problem 8, where the phases were spaces, sign, digits). Each phase is a `while` loop with a bound check first.

The library route, `split`, reads the whole string and builds every word only to use the last one. It is correct
and short; the differences between languages are worth knowing:

| Call | Behaviour |
|---|---|
| Python `s.split()` | splits on runs of whitespace, no empty strings |
| Python `s.split(" ")` | splits on every single space: empty strings appear |
| Java `s.split(" ")` | keeps leading empty strings, drops trailing ones |
| Java `s.trim().split(" +")` | the equivalent of Python's `split()` for spaces |

## Approaches

### 1. Scan from the end: skip spaces, count letters

**Complexity.** Time O(length of the last word + trailing spaces), at most O(n). Space O(1).

**Choose it when** asked this question.

<!-- code: scan_from_end -->

### 2. Split into words

**Complexity.** Time and space O(n).

**Choose it when** brevity matters more than the extra pass.

<!-- code: split -->

## The general form

*Tokenise a string by hand with an index and run-skipping loops:*

- 151 Reverse Words in a String, 186 (in place): collect or reverse the words.
- 434 Number of Segments in a String: count the starts of runs.
- 8 String to Integer (atoi), 65 Valid Number: more phases.
- 68 Text Justification: words re-packed into lines.

## Edge cases

- Trailing spaces after the last word.
- A single word, with or without spaces around it.
- The last word starting at index 0.

## Related problems

- 151 Reverse Words in a String, 434 Number of Segments in a String, 557 Reverse Words in a String III.
