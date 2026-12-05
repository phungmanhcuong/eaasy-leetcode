## The task

Decode a string written with the rule `k[text]` = `text` repeated `k` times; groups can be nested
(`3[a2[c]]` = `accaccacc`). The input is always well formed, and digits appear only as repeat counts.

## Background

**Nested structure means a stack**, explicit or as recursion. When a `[` is met, the work on the current level
is suspended and a new level begins; at the matching `]` the inner result is finished and must be combined with
exactly the state that was suspended. Last opened, first closed.

**What to save at `[`:** the text assembled so far on this level, and the repeat count that preceded the
bracket. **What to do at `]`:** pop both, and continue with `saved text + count × inner text`.

```text
3[a2[c]]
 '3'  num = 3
 '['  push ("", 3)        cur = ""
 'a'  cur = "a"
 '2'  num = 2
 '['  push ("a", 2)       cur = ""
 'c'  cur = "c"
 ']'  pop ("a", 2)        cur = "a" + "c"·2 = "acc"
 ']'  pop ("", 3)         cur = "" + "acc"·3 = "accaccacc"
```

**Multi-digit counts** are accumulated digit by digit (`num = num·10 + digit`) and reset when the bracket opens.

**The same thing as a grammar.** The encoded strings follow

```text
text  := ( letter | number '[' text ']' )*
```

and a **recursive-descent parser** mirrors it: one function decodes a `text`, calling itself for the inside of
each bracket and returning at `]`. A shared position index moves through the input. The call stack plays the
role of the explicit stack; this style scales to richer grammars (calculators 224 / 772, problem 726, 736).

**Size of the result.** The output can be much longer than the input (each level multiplies); the running time
is proportional to the output, which is unavoidable since it has to be written. Building with a string builder
or a list of parts avoids quadratic copying.

## Approaches

### 1. One stack of (text before the bracket, repeat count)

**Complexity.** O(length of the decoded string) time and space.

**Choose it when** asked this question.

<!-- code: stack -->

### 2. Recursive descent: a function that decodes until the matching ']'

**Complexity.** The same; recursion depth = nesting depth.

**Choose it when** you prefer to follow the grammar; easier to extend.

<!-- code: recursive_descent -->

## The general form

*Evaluate a nested bracket expression:* push the outer context at an opening bracket, combine at the closing
one.

| Problem | Saved context | Combine at the closing bracket |
|---|---|---|
| 394 Decode String | text so far, repeat count | text + count × inner |
| 224 Basic Calculator | sum so far, sign | sum + sign × inner |
| 726 Number of Atoms | atom counts so far | merge inner counts × multiplier |
| 856 Score of Parentheses | score so far | outer + max(2 × inner, 1) |
| 1190 Reverse Substrings Between Each Pair of Parentheses | text so far | text + reversed inner |
| 385 Mini Parser | the list being built | append the inner list |

## Edge cases

- No brackets at all.
- Counts with several digits.
- Letters before, between and after groups.
- Nesting several levels deep.

## Related problems

- 224 Basic Calculator, 726 Number of Atoms, 856 Score of Parentheses, 1190.
