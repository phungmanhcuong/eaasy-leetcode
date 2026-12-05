## The task

People stand in a queue with different heights, all looking to the right. Person `i` can see person `j` if
everyone between them is shorter than both. For each person, count how many people they can see.

## Background

**Go from the right with a stack** of the people who are not hidden from the left. For a new person:

- every shorter person on the stack is visible to them, and is now hidden from everyone further left (this new
  person is taller and in front): pop them and count them;
- the first person on the stack who is taller is also visible, and blocks everyone behind.

Each person is pushed and popped once: O(n). This is the "next greater element" stack
([problem 496](../0496-next-greater-element-i/README.md)).

## Approaches

### 1. Go from the right with a stack of people that are still visible from the left; each person sees everyone shorter they pop, plus the first taller one left on the stack

**Complexity.** O(n).

<!-- code: stack_of_taller -->

## The general form

*"How many can I see before a taller one?": a monotonic stack.*

- 1944 Number of Visible People in a Queue.
- 739 Daily Temperatures.
- 496 Next Greater Element I.

## Edge cases

- The last person (sees nobody).

## Related problems

- 739, 496.
