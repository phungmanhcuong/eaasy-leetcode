## The task

The first appearance of each letter in `key` (ignoring spaces) defines the cipher: the first new letter means `a`, the
second `b`, and so on. Decode `message` (spaces stay).

## Background

**Build the table while reading the key,** then translate the message letter by letter.

## Approaches

### 1. Read the key and map each new letter, in order of first appearance, to a, b, c, ...; then translate the message, keeping spaces

**Complexity.** O(key + message).

<!-- code: substitution_table -->

## The general form

*Substitution ciphers: build the letter table, then translate.*

- 2325 Decode the Message.
- 1309 Decrypt String from Alphabet to Integer Mapping.

## Edge cases

- Repeated letters in the key (only the first counts).

## Related problems

- 1309.
