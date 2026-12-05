## The task

Given only `rand7()`, which returns a uniform random integer from 1 to 7, implement `rand10()`, uniform from 1
to 10. The follow-up asks to minimise the expected number of calls to `rand7()`.

## Background

**What does not work.** `rand7() + rand7()` is not uniform (a sum of two dice has a triangular distribution);
`rand7() * 10 / 7` and `rand7() % …` variants produce only 7 distinct outcomes or uneven groups. A correct
construction needs two ideas.

**1. Combine draws into a uniform number on a larger range.** Two independent draws `a, b` give 49 equally
likely pairs; number them like the cells of a 7 × 7 table:

```text
index = (a − 1) · 7 + b          uniform on 1 … 49
```

This is writing a two-digit number in base 7. (Multiplying the draws, or adding them, does not give equally
likely values.)

**2. Rejection sampling.** 49 is not a multiple of 10, so the 49 outcomes cannot be split evenly into 10 groups.
Keep only a range whose size **is** a multiple of 10 (1 … 40: four outcomes per result) and **redraw** when the
index falls outside. Conditioned on being accepted, the value is uniform on 1 … 40, so `(index − 1) % 10 + 1` is
uniform on 1 … 10.

**Expected cost.** An attempt succeeds with probability 40/49 and uses 2 calls: the expected number of calls is
`2 · 49/40 = 2.45`. The loop terminates with probability 1 (the chance of `k` rejections in a row is
`(9/49)ᵏ`).

**Wasting less randomness.** A rejected index 41 … 49 is still a uniform number in 1 … 9: use it instead of a
fresh first draw. With one more `rand7()` it yields a uniform number in 1 … 63, of which 60 are usable; the
leftover (1 … 3) with another draw gives 1 … 21, of which 20 are usable. The expected number of calls drops to
about 2.19.

**The general recipe: `randN` from `randM`.** Combine `k` draws into a uniform number on `1 … Mᵏ` with
`Mᵏ ≥ N`, accept the largest multiple of `N` below it, reject the rest. Rejection sampling is the standard way
to obtain an **exactly** uniform distribution from a source that does not fit (problem 478 uses it in
geometry).

## Approaches

### 1. Two draws give a uniform number in 1..49; accept 1..40, otherwise draw again

**Complexity.** 2.45 calls of `rand7` on average.

**Choose it when** asked this question.

<!-- code: rejection_sampling -->

### 2. The same, but a rejected value is reused as part of the next attempt

**Complexity.** About 2.19 calls on average.

**Choose it when** the follow-up is asked.

<!-- code: reuse_leftovers -->

## The general form

See the uniformity list in [problem 384](../0384-shuffle-an-array/README.md). *Exact uniform sampling from an
awkward space by rejection:*

- 470 Implement Rand10() Using Rand7() (integers).
- 478 Generate Random Point in a Circle (points of a square that fall inside the circle).
- 710 Random Pick with Blacklist (rejection, or remapping when rejection would be slow).
- 528 Random Pick with Weight (non-uniform on purpose: prefix sums).
- generating a random number below `n` from random bits (reject values ≥ n).

## Edge cases

- Indices 41 … 49 (must not be mapped to results).
- The modulo mapping `(index − 1) % 10 + 1` (off-by-one errors make 10 unreachable or over-represent 1).

## Related problems

- 478 Generate Random Point in a Circle, 384 Shuffle an Array, 528 Random Pick with Weight, 710.
