## The task

Each enemy has some energy. You may:

- beat an enemy whose energy is at most yours: gain 1 point, lose that much energy (the enemy stays);
- if you have at least 1 point, absorb an unmarked enemy: gain its energy, and it is marked (gone).

Return the most points.

## Background

**Beat the weakest, absorb the rest.** Points are cheapest from the weakest enemy, and it can be beaten again and again. Every other enemy is
worth more as energy. With one point from the weakest, you can absorb all the others. So all energy (yours plus all enemies except the
weakest) gets spent on the weakest: `(current + sum − min) / min` points.

If you cannot beat even the weakest enemy once, you get 0.

## Approaches

### 1. Points only come from the weakest enemy (cheapest to beat again and again); energy comes from absorbing every other enemy; if you cannot beat the weakest even once, the answer is 0

**Complexity.** O(n).

<!-- code: weakest_enemy -->

## The general form

*Spend on the cheapest option, earn from everything else.*

- 3207 Maximum Points After Enemy Battles.
- 2551 Put Marbles in Bags.

## Edge cases

- Starting energy below every enemy (0).

## Related problems

- 2551.
