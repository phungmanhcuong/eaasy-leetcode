## The task

An array of integers holds bytes (only the lowest 8 bits of each integer are used). Decide whether it is a valid
UTF-8 byte sequence according to the simplified rules:

```text
1 byte :  0xxxxxxx
2 bytes:  110xxxxx 10xxxxxx
3 bytes:  1110xxxx 10xxxxxx 10xxxxxx
4 bytes:  11110xxx 10xxxxxx 10xxxxxx 10xxxxxx
```

## Background

**UTF-8 is a prefix code with self-describing lengths.** The number of leading 1 bits of the first byte of a
character says how many bytes the character occupies; every following byte starts with `10`. Because no byte
pattern is a prefix of another, a decoder can tell where characters begin without any separators: the design
that makes UTF-8 robust and compatible with ASCII (`0xxxxxxx`).

**A two-state parser.** Keep one counter, `pending` = continuation bytes still owed:

```text
pending > 0:   the byte must be 10xxxxxx; pending −= 1
pending = 0:   the byte starts a character:
                 0xxxxxxx → pending = 0        110xxxxx → 1
                 1110xxxx → 2                  11110xxx → 3
                 anything else (10xxxxxx, 11111xxx) → invalid
end of data:   valid only if pending = 0
```

**Testing leading bits.** Shift the uninteresting bits away and compare: `b >> 5 == 0b110` reads "the top three
bits are 110". Equivalent with masks: `(b & 0b11100000) == 0b11000000`. Order matters only in that each pattern
is checked with its own shift.

**The three ways to be invalid:** a continuation byte where a lead byte is expected, a non-continuation byte
where a continuation is expected, and data that ends in the middle of a character.

(Real UTF-8 has further rules that this problem leaves out: no overlong encodings such as `11000000 10000000`,
no code points above U+10FFFF, no surrogates.)

## Approaches

### 1. Read the lead byte's length from its high bits, then expect that many continuation bytes

**Complexity.** O(n) time, O(1) space.

<!-- code: count_continuations -->

## The general form

*Validate or decode a byte stream with a small state machine:*

- 393 UTF-8 Validation (lengths encoded in leading bits).
- 717 1-bit and 2-bit Characters (a prefix code over bits).
- 65 Valid Number, 8 String to Integer (states of a lexer).
- 271 Encode and Decode Strings, 443 String Compression (length-prefixed or run-length formats).
- 91 Decode Ways (count decodings when the code is *not* prefix-free).

## Edge cases

- A lone continuation byte; a lead byte at the very end.
- A byte with five or more leading ones.
- Integers above 255 (mask to 8 bits).
- Extra continuation bytes after a complete character.

## Related problems

- 717 1-bit and 2-bit Characters, 65 Valid Number, 271 Encode and Decode Strings, 191 Number of 1 Bits.
