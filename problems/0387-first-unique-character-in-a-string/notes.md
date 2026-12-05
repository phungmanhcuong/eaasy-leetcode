## The task

Return the index of the first character of a string that occurs exactly once in it, or −1 if there is none.

## Background

**Two passes: count, then look.** Whether a character is unique depends on the **whole** string, so nothing can
be decided on the first visit. Pass 1 counts every letter; pass 2 walks the string in order and returns the
first position whose letter has count 1. The second pass goes over the **string** (to respect positions), not
over the counters.

**One pass over the string.** If the string is very long or arrives as a stream, a second pass over it may be
unwelcome. Record per letter the index of its occurrence and a "seen twice" marker; afterwards only the 26
table entries are inspected, and the smallest recorded index wins. The string itself is read once.

**The streaming version** (problem 1429, First Unique Number, and the classic "first non-repeating character in
a stream") must answer after every arrival: keep a queue of candidates in arrival order plus counts, and pop
the front while it is no longer unique.

The pattern is the plain use of a frequency table: when the question is about how often things occur, count
first, then answer with lookups.

## Approaches

### 1. Count every letter, then find the first index whose letter has count 1

**Complexity.** O(n) time, O(1) space (26 counters).

**Choose it when** asked this question.

<!-- code: count_then_scan -->

### 2. One pass over the string recording positions, then a pass over the 26 letters

**Complexity.** O(n + 26) time, O(1) space.

**Choose it when** the string should be read only once.

<!-- code: first_index_per_letter -->

## The general form

See the frequency tables in problems 242 and 383. First / only occurrence questions:

- 387 First Unique Character in a String.
- 1429 First Unique Number (streaming: queue + counts).
- 2351 First Letter to Appear Twice (a set, stop at the first repeat).
- 451 Sort Characters By Frequency, 347 Top K Frequent Elements (use the counts for ordering).
- 136 Single Number (one unique among pairs: XOR, no table).

## Edge cases

- No unique character.
- A single character.
- The unique character at the very end.
- Several unique characters (the leftmost wins).

## Related problems

- 383 Ransom Note, 242 Valid Anagram, 451 Sort Characters By Frequency, 1429.
