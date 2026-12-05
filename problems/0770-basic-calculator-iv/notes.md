## The task

Simplify an expression with `+`, `-`, `*`, parentheses, integers and lower-case variable names. Some variables
are given values and are substituted. Return the resulting polynomial as a list of terms such as `"-1*a*b"`:
terms of higher degree first, equal degrees ordered alphabetically by their variables; a term with coefficient
0 is omitted; the constant term has no variables.

## Background

Three separate jobs, each simple once separated: **parse**, **compute on polynomials**, **format**.

**1. A data model for polynomials.** A polynomial is a map

```text
term (sorted tuple of variable names, with repetition)  →  integer coefficient
        ()            the constant              ("a", "a", "b")   means a·a·b
```

Sorting the variables inside a term makes `a*b` and `b*a` the **same key**: a canonical form, so like terms
merge automatically.

- **Addition / subtraction:** add or subtract coefficients key by key.
- **Multiplication:** every pair of terms multiplies: concatenate the variable tuples, sort, multiply the
  coefficients, accumulate.
- A number is `{(): value}`; an unknown variable is `{(name,): 1}`; a known variable is its number.

**2. Parsing with precedence: recursive descent.** The grammar encodes "`*` binds tighter than `+` and `−`":

```text
expr := term (("+" | "-") term)*
term := atom ("*" atom)*
atom := number | variable | "(" expr ")"
```

One function per rule; each returns a polynomial. Left-associativity comes from the loops. This is the
calculator of problems 224 / 227 / 772 with polynomial values instead of integers: *the parser does not care
what a "value" is, as long as +, − and × are defined on it.*

**3. Formatting.** Drop zero coefficients; sort by `(−degree, variables)`; print the coefficient followed by
`*variable` for each variable.

**Size.** Expanding products can produce many terms (the fifth example yields 22); the limits keep it small.

**Design lesson.** Substitution happens **at the leaves** (when an atom is read); simplification happens **in
the data structure** (canonical keys, coefficient sums). No special pass is needed for either.

## Approaches

### 1. Parse with precedence into a polynomial (map from a sorted variable tuple to a coefficient), then format

**Complexity.** Linear in the tokens for parsing; polynomial arithmetic proportional to the number of terms
produced.

<!-- code: parse_to_polynomial -->

## The general form

*An expression evaluator parameterised by its value type:*

| Problem | Values | Operators |
|---|---|---|
| 224 Basic Calculator | integers | + − ( ) |
| 227 Basic Calculator II | integers | + − × ÷ |
| 772 Basic Calculator III | integers | all, with brackets |
| 770 Basic Calculator IV | polynomials | + − × with brackets |
| 640 Solve the Equation | linear forms (a·x + b) | + − |
| 736 Parse Lisp Expression | integers with scopes | prefix forms |

## Edge cases

- Everything cancels (empty list); a zero constant is not printed.
- Like terms written in different orders.
- Variables multiplied by 0.
- Substituted variables inside products.
- Ordering: degree first, then lexicographic on the variable list.

## Related problems

- 224 Basic Calculator, 772 Basic Calculator III, 736 Parse Lisp Expression, 640.
