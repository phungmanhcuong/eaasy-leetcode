## The task

Return the string with every upper-case letter replaced by the same letter in lower case.

## Background

**ASCII layout.** The upper-case letters occupy codes 65 … 90 (`A` … `Z`), the lower-case letters 97 … 122.
Corresponding letters differ by exactly **32**:

```text
'A' = 65 = 0100 0001          'a' = 97 = 0110 0001
```

So converting is `c + 32` for characters in `'A' … 'Z'` and nothing for all others.

**The bit view.** 32 is a single bit (bit 5). Hence the classic tricks:

| Operation | Expression |
|---|---|
| to lower case | `c \| 32` |
| to upper case | `c & ~32` |
| toggle case | `c ^ 32` |

They are valid **only for letters**: applied to other characters they change them (`'@' | 32` is a backquote),
so the range check stays.

**Characters next to the ranges** (`@` = 64, `[` = 91, a backquote = 96, `{` = 123) are the natural test for an
off-by-one in the comparison.

**In real code use the library** (`toLowerCase`, `lower`): beyond ASCII, case mapping depends on the alphabet
and even the locale (the Turkish dotless i, the German ß); the arithmetic above covers only the 26 English
letters, which is what this problem's input contains.

## Approaches

### 1. Add 32 to every character between 'A' and 'Z'

**Complexity.** O(n) time.

**Choose it when** asked to implement the conversion.

<!-- code: ascii_offset -->

### 2. The library function

**Complexity.** O(n) time.

**Choose it when** writing real code.

<!-- code: library_call -->

## The general form

*Character arithmetic on ASCII codes:*

- 709 To Lower Case (shift by 32).
- 520 Detect Capital, 125 Valid Palindrome (classify and normalise characters).
- 784 Letter Case Permutation (toggle bit 5).
- 13 / 8 / 415 (digit characters: `c − '0'`).
- 242 Valid Anagram (index a count array by `c − 'a'`).

## Edge cases

- Non-letters (unchanged).
- The characters just outside `A … Z`.
- Already lower-case input.

## Related problems

- 520 Detect Capital, 784 Letter Case Permutation, 125 Valid Palindrome.
