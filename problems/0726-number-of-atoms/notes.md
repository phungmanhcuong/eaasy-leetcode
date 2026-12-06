## The task

Parse a chemical formula with element names (an upper-case letter followed by lower-case letters), optional
counts, and nested parentheses with optional multipliers. Return the count of each element as a string: names
in sorted order, each followed by its count when the count is greater than 1.

## Background

**The grammar.**

```text
formula  = (element [count] | "(" formula ")" [count])*
element  = Upper lower*
```

Nested brackets with a multiplier **after** the group: the structure of problem 394 (decode string) with the
multiplier on the other side.

**Left to right: a stack of counters.** Keep one count map per open group.

- `(`: push a new empty map;
- an element with its count: add to the top map;
- `)` followed by a number `m`: pop the top map, multiply every count by `m`, and **merge** it into the map
  below.

At the end one map remains. A deeply nested formula re-multiplies inner counts at every level: O(n²) map
updates in the worst case; fine for n ≤ 1000.

**Right to left: a stack of multipliers.** Scanning from the right, the multiplier of a group is met **before**
its contents. Keep a stack whose top is the product of all multipliers in force:

- read a number (if any), then look at the character before it;
- `)`: push `top × number`;
- `(`: pop;
- an element name (read backwards to its upper-case letter): add `number × top` to its count.

Every atom is added exactly once, with its final multiplicity: O(n), one map, no merging. *When the modifier
follows the thing it modifies, scanning backwards lets you know the modifier first*: the same trick simplifies
postfix-style inputs elsewhere.

**Lexing details.** A name is one upper-case letter plus any lower-case letters (`C`, `Co`, `Cu` are different
elements); a missing count means 1; counts have several digits.

**Output.** Sort the names (a `TreeMap`, or `sorted`), append the count only if it exceeds 1.

## Approaches

### 1. Left to right with a stack of count maps; a closing bracket multiplies the top map and merges it down

**Complexity.** O(n² log n) in the worst case (repeated merging into sorted maps), O(n) space.

**Choose it when** asked this question; the direct translation of the grammar.

<!-- code: stack_of_counters -->

### 2. Right to left with a stack of multipliers: every atom is counted once with the product in force

**Complexity.** O(n) time plus sorting the names: O(n log n) in total, O(n) space.

**Choose it when** a linear scan is wanted.

<!-- code: right_to_left_multiplier -->

## The general form

*Nested groups with multipliers: a stack of partial results, or a stack of the multipliers in force.*

- 726 Number of Atoms (multiplier after the group).
- 394 Decode String (multiplier before the group).
- 636 Exclusive Time of Functions, 856 Score of Parentheses (values of nested structures).
- 224 Basic Calculator (signs in force for bracketed sub-expressions: the same "product of enclosing
  modifiers" stack).
- 385 Mini Parser, 439 Ternary Expression Parser.

## Edge cases

- No brackets; brackets without a multiplier.
- Nested groups (multipliers multiply).
- The same element inside and outside a group (counts add up).
- Two-letter names sharing a first letter with a one-letter name; multi-digit counts.

## Related problems

- 394 Decode String, 224 Basic Calculator, 856 Score of Parentheses, 636.
