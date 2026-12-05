## The task

`next(price)` receives today's price and returns its **span**: the number of consecutive days ending today
(inclusive) on which the price was less than or equal to today's.

## Background

**The span reaches back to the previous strictly greater price.** If the last day with a higher price was `d`
days ago, the span is `d`. So this is the **previous greater element** problem (the mirror of 496 / 739) asked
online, one element at a time.

**Monotonic stack with compressed history.** Keep a stack of `(price, span)` pairs whose prices strictly
decrease from bottom to top. For a new price:

```text
span = 1
while the top price <= price:   span += (span of the top);  pop
push (price, span)
```

A popped day can never matter again: any later day that looks back past today must have a price above today's,
hence above the popped one, and will skip the whole block at once. Carrying the **span** of each popped entry
means the days it had already absorbed are skipped without being revisited.

**Amortised O(1).** Every price is pushed once and popped at most once: `n` calls cost O(n) in total, although
a single call can pop many entries.

**Indices instead of spans.** Equivalent: store `(price, day index)` and return `today − index of the new
top` (or `today + 1` if the stack is empty). Spans avoid keeping a day counter.

**Comparison `≤`.** Days with an equal price belong to the span, so equal prices are popped too.

## Approaches

### 1. Decreasing stack of (price, span): a new price absorbs every smaller-or-equal price before it

**Complexity.** Amortised O(1) per call, O(n) space in the worst case (falling prices).

**Choose it when** asked this question.

<!-- code: stack_of_price_and_span -->

### 2. Keep all prices and count backwards on every call

**Complexity.** O(n) per call (marked slow).

<!-- code: scan_back -->

## The general form

See the monotonic-stack table in [problem 739](../0739-daily-temperatures/README.md).

- 901 Online Stock Span (distance to the previous greater, online).
- 739 Daily Temperatures (distance to the next greater, offline).
- 496 / 503 Next Greater Element.
- 84 Largest Rectangle in Histogram (previous and next smaller).
- 1019 Next Greater Node In Linked List.

## Edge cases

- Rising prices (each span covers everything so far).
- Falling prices (all spans are 1; the stack grows).
- Equal prices (included in the span).
- A high price that stops every later span.

## Related problems

- 739 Daily Temperatures, 496 Next Greater Element I, 84, 1019.
