## The task

Validate a code snippet against these rules: the whole text is wrapped in **one** valid closed tag
`<NAME>content</NAME>`; a tag name consists of 1 to 9 upper-case letters; the content may contain other valid
closed tags, plain text and `<![CDATA[ … ]]>` sections, whose inside is not parsed; no unmatched `<`, and no
unbalanced or wrongly nested tags.

## Background

A small **parser**: nesting → a stack (problems 20, 394), plus a rule list where the difficulty is being
complete.

**Decide by what the text starts with at the current position**, most specific pattern first:

| At position `i` the text starts with | Action |
|---|---|
| `<![CDATA[` | must be inside a tag; jump to just after the next `]]>` (no parsing inside); fail if there is none |
| `</` | read the name up to `>`; it must equal the name on top of the stack; pop |
| `<` | read the name up to `>`; validate it (1 to 9 upper-case letters); push |
| anything else | plain text: allowed only inside a tag; advance |

The order matters: `<![CDATA[` and `</` both begin with `<`, so they must be tested before the generic opening
tag.

**The "single root" rule** is the subtle one. Everything must be inside the outermost tag, so:

- at the very beginning the text must start with an opening tag (plain text or CDATA with an empty stack fails);
- if the stack becomes **empty before the end** of the text, the root has closed and whatever follows is
  outside it: invalid (`<A></A><B></B>`, `<A></A>x`);
- at the end the stack must be empty.

One check at the top of the loop, "not at the start and the stack is empty → invalid", covers the middle case.

**CDATA is opaque.** Inside it, `<`, `>`, tags and even another `<![CDATA[` are plain characters; the section
ends at the **first** `]]>`.

**Method.** For rule-heavy validation, write the dispatch table first, then the list of failure cases, and test
each one: empty names, long names, lower-case names, missing `>`, wrong closing name, text outside the root,
unterminated CDATA.

## Approaches

### 1. Scan the text, handling CDATA, closing tags and opening tags, with a stack of open tag names

**Complexity.** O(n) time (each character is passed a constant number of times), O(n) space for the stack.

<!-- code: stack_parser -->

## The general form

See the bracket table in [problem 394](../0394-decode-string/README.md) and the validation list in
[problem 468](../0468-validate-ip-address/README.md).

- 591 Tag Validator (named brackets, opaque sections, one root).
- 20 Valid Parentheses (the stack skeleton).
- 71 Simplify Path, 388 Longest Absolute File Path (stack of path components).
- 722 Remove Comments (opaque sections with two delimiters).
- 65 Valid Number (flat rules: a state machine without a stack).

## Edge cases

- Text or CDATA outside the root tag; two root tags.
- Tag names that are empty, too long, or not upper-case letters.
- A closing tag that does not match the innermost open tag.
- Tag-like text inside CDATA; an unterminated CDATA section.
- A `<` that never gets its `>`.

## Related problems

- 20 Valid Parentheses, 722 Remove Comments, 394 Decode String, 468 Validate IP Address.
