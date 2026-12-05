## The task

For each node of a linked list, find the value of the **first later node with a strictly larger value** (0 if
there is none). Return the answers as an array.

## Background

**Next greater element, on a list.** The classic monotonic-stack problem (496, 739). Scan left to right; the
stack holds the positions that are still **waiting** for a larger value. Their values are decreasing from
bottom to top: if a later one were larger, it would already have resolved the earlier one.

```text
for each value v at position p:
    while stack not empty and value[top] < v:  answer[top] = v;  pop
    push p
```

Whatever remains on the stack has no greater element: 0.

**List specifics.** A linked list has no indices and its length is unknown: record values (and answers) in
growing arrays as the list is walked, so that positions exist. One pass over the list suffices.

**Amortised O(n).** Each position is pushed once and popped at most once.

**Strictly greater.** Equal values do not resolve each other (`<`, not `≤`, in the pop condition).

**Alternative.** Reverse the list (or recurse to the end) and process from the back keeping a stack of
candidate values: also O(n).

## Approaches

### 1. Walk the list keeping a stack of positions still waiting for a larger value

**Complexity.** O(n) time, O(n) space.

<!-- code: stack_of_waiting_indices -->

## The general form

See the monotonic-stack table in [problem 739](../0739-daily-temperatures/README.md).

- 1019 Next Greater Node In Linked List.
- 496 Next Greater Element I, 503 Next Greater Element II (circular).
- 739 Daily Temperatures (distance instead of value).
- 901 Online Stock Span (previous greater, online).
- 2487 Remove Nodes From Linked List (keep nodes with no greater node to the right).

## Edge cases

- A single node.
- Decreasing values (all zeros).
- Equal values (not greater).
- A maximum at the end that resolves everything before it.

## Related problems

- 496, 503, 739 Daily Temperatures, 2487.
