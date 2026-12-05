## The task

Potions are brewed in order, each passing through all wizards in order. Wizard `i` spends `skill[i] · mana[j]` on potion `j`. A potion must go
to the next wizard the moment the current one finishes (no waiting). Return the time the last potion is done.

## Background

**No waiting fixes the whole schedule from the start time.** If potion `j` starts at time `s`, it reaches wizard `i` at
`s + mana[j] · (skill of wizards before i)`.

**Earliest start.** Each wizard must have finished the previous potion before this one arrives:
`s ≥ done[i] − mana[j] · (skill before i)` for every `i`. Take the largest of these, then update every wizard's finish time.

## Approaches

### 1. Keep when each wizard finishes the previous potion; a new potion that starts at time s reaches wizard i at s + mana * (skill of wizards before i), so s must be at least done[i] minus that for every i; take the largest and update the finish times

**Complexity.** O(n · m).

<!-- code: earliest_start -->

## The general form

*Pipelines with no waiting: one start time fixes everything, so take the largest lower bound over all stages.*

- 3494 Find the Minimum Amount of Time to Brew Potions.
- 1834 Single-Threaded CPU.

## Edge cases

- One wizard.

## Related problems

- 1834.
