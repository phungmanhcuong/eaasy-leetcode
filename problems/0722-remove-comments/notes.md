## The task

Remove the comments from a C++ source given as a list of lines: `//` starts a comment that runs to the end of
the line; `/* … */` is a block comment that may span lines. Lines that become empty are dropped; when a block
comment swallows line breaks, the surrounding pieces are joined into one line.

## Background

**A tiny lexer: a state machine with two states.** Scan the characters with a flag `inBlock`.

| State | Next two characters | Action |
|---|---|---|
| normal | `/*` | enter the block; skip **both** characters |
| normal | `//` | ignore the rest of this line |
| normal | anything else | copy one character to the output line |
| in block | `*/` | leave the block; skip both characters |
| in block | anything else | skip one character |

**Rules that follow from "the first marker wins":**

- inside a block comment, `//` and `/*` mean nothing;
- inside a line comment, `/*` means nothing;
- `/*/` does **not** open and close a comment: after consuming `/*` the scan continues *after* the star, so the
  star cannot be reused for `*/`. Advancing by two characters on a marker is what implements this.

**Lines.** The output buffer is flushed at the end of an input line **only if no block comment is open**;
otherwise the next input line continues the same output line (`a/*…` + `…*/b` → `ab`). Empty buffers are not
emitted.

**The regular-expression version.** Join the lines with `\n` and delete matches of

```text
//.*            a line comment (the dot does not match a newline)
/\*[\s\S]*?\*/   a block comment: shortest match, across newlines
```

A regex engine scans left to right and tries the alternatives at each position, so whichever marker comes
first opens its comment, exactly like the state machine. Then split on `\n` and drop empty lines. (The lazy
`*?` matters: a greedy match would run to the **last** `*/` of the file.)

**Real languages** add a third and fourth state: string and character literals, in which comment markers are
plain text. The problem guarantees none appear; a production comment stripper must track them.

## Approaches

### 1. Scan character by character with one flag: inside a block comment or not

**Complexity.** O(total characters).

**Choose it when** asked this question.

<!-- code: scan_with_block_flag -->

### 2. Join the lines and delete both kinds of comment with one regular expression

**Complexity.** O(total characters).

**Choose it when** a concise solution is acceptable and the regex can be explained.

<!-- code: regex_on_joined_text -->

## The general form

*Scanning text with a small set of modes:*

- 722 Remove Comments (normal / block comment).
- 591 Tag Validator (tags, CDATA, content).
- 65 Valid Number, 8 String to Integer (atoi) (sign / digits / exponent states).
- 468 Validate IP Address, 393 UTF-8 Validation.
- 71 Simplify Path, 1410 HTML Entity Parser.

## Edge cases

- `/*/` (does not close itself).
- `//` inside a block comment; `/*` inside a line comment.
- A block comment that joins the beginning of one line with the end of another.
- Lines that become empty; a line consisting only of spaces is kept.

## Related problems

- 591 Tag Validator, 1410 HTML Entity Parser, 71 Simplify Path.
