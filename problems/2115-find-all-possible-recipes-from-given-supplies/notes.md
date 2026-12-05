## The task

Each recipe needs a list of ingredients; an ingredient can itself be another recipe. You have unlimited amounts of the
supplies. Return every recipe you can make (any order).

## Background

**This is a topological sort that starts from what you have.** For each recipe, count how many of its ingredients are
still missing. Put the supplies in a queue. Each item taken from the queue lowers the count of every recipe that uses
it. When a recipe's count reaches 0, it can be made, and it joins the queue as a new ingredient.

**Recipes that need each other in a loop** never reach 0, so they are never made. That is correct.

## Approaches

### 1. Count how many ingredients each recipe still misses; start a queue with the supplies; each item you have lowers the count of the recipes that use it; a recipe whose count hits 0 can be made and joins the queue

**Complexity.** O(total number of ingredients).

<!-- code: kahn_from_supplies -->

## The general form

See [problem 207](../0207-course-schedule/README.md): Kahn's algorithm, "ready when nothing is missing".

- 2115 Find All Possible Recipes from Given Supplies.
- 207 Course Schedule.

## Edge cases

- Recipes that need each other.
- An ingredient nobody supplies.

## Related problems

- 207.
