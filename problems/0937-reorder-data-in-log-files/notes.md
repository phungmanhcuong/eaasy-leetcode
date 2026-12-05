## The task

Each log is `identifier content…`. *Letter-logs* have a content of lowercase words, *digit-logs* a content
of digits. Reorder: all letter-logs first, sorted by **content**, ties by **identifier**; then all digit-logs
in their **original order**.

## Background

**A multi-level ordering.** Three rules:

1. letter-logs before digit-logs;
2. among letter-logs: by content, then by identifier;
3. among digit-logs: input order.

**Partition, sort one part, concatenate.** Split each log at its first space; the type is decided by the
first character of the content (a content is all letters or all digits). Sort only the letter-logs with the
key `(content, identifier)` and append the digit-logs untouched.

**Alternatively: one stable sort with a composite key.** `key = (0, content, identifier)` for letter-logs and
`(1,)` for digit-logs. Because the sort is **stable**, digit-logs with equal keys keep their relative order.
Python's `sorted` and Java's object sort (Timsort) are stable; a sort of primitives or an unstable algorithm
would not be allowed here.

**Comparator rules.** A comparator must be consistent (antisymmetric, transitive). Comparing "content first,
then identifier" as a tuple satisfies this; ad-hoc branching ("if a is a digit-log return 1") often violates
it when both are digit-logs.

**String comparison is lexicographic**: a string that is a prefix of another comes first (`"art" <
"art cab"`), because the space (code 32) is smaller than any letter.

## Approaches

### 1. Separate letter-logs from digit-logs; sort the letter-logs by (content, identifier); append the digit-logs unchanged

**Complexity.** O(n log n) comparisons, each up to the log length.

<!-- code: partition_and_sort -->

## The general form

*Sorting by a composite key, with stability where order must be preserved:*

- 937 Reorder Data in Log Files.
- 179 Largest Number (comparator on concatenations).
- 1451 Rearrange Words in a Sentence (stable by length).
- 1122 Relative Sort Array (rank from another array).
- 406 Queue Reconstruction by Height (two-level key, then insertion).

## Edge cases

- Letter-logs with identical content (identifier decides).
- Only digit-logs (unchanged).
- A content that is a prefix of another.
- Identifiers made of digits (the type depends on the content, not the identifier).

## Related problems

- 179 Largest Number, 1122 Relative Sort Array, 1451.
