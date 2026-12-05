## The task

Reverse the **letters** of a string while every other character stays at its position.

## Background

**Reversal with a filter.** The plain reversal (344) swaps positions `lo` and `hi` and moves both inwards.
Here each pointer first **skips** characters that are not letters; only when both rest on letters are they
swapped.

```text
lo not a letter → lo += 1
hi not a letter → hi −= 1
both letters    → swap, lo += 1, hi −= 1
```

One step per iteration keeps the loop condition `lo < hi` valid without nested loops (nested skipping loops
need their own bounds checks).

**The stack view.** Reversing a subsequence in place is: read the selected items in order, write them back in
reverse order into the same positions. Push all letters; then walk the string again and replace each letter
position by a pop. Clear, at the cost of an extra pass and O(n) memory.

**The same skeleton** with a different filter: 345 (reverse only the vowels), 125 (compare only the
alphanumerics), 2000 (reverse a prefix).

**"Is a letter".** English letters only: `Character.isLetter` / `str.isalpha` are fine for the given ASCII
input (codes 33 to 122, no quotes or backslashes); for strict ASCII checks compare against the ranges
`A-Z` and `a-z`: the characters `@ [ `` ` `` {` just outside those ranges are the usual off-by-one test.

## Approaches

### 1. Pointers from both ends that skip non-letters and swap letters

**Complexity.** O(n) time; the character array is the only extra memory.

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Collect the letters; rebuild the string taking letters from the end of that list

**Complexity.** O(n) time and space.

<!-- code: stack_of_letters -->

## The general form

*Two pointers from both ends that skip elements failing a predicate:*

- 917 Reverse Only Letters (letters).
- 345 Reverse Vowels of a String (vowels).
- 125 Valid Palindrome (alphanumerics, compared instead of swapped).
- 344 Reverse String (no filter).
- 905 Sort Array By Parity (swap when both are on the wrong side).

## Edge cases

- No letters at all (unchanged).
- Non-letters at the ends.
- Mixed case (case travels with the letter).
- A single character.

## Related problems

- 345 Reverse Vowels of a String, 344 Reverse String, 125 Valid Palindrome.
