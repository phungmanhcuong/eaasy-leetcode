## The task

Two `n × n` binary images are given. Slide one over the other by any whole number of cells (no rotation);
cells pushed outside are lost. Return the largest possible number of positions where both images have a 1.

## Background

**Brute force over shifts.** A translation is a vector `(dr, dc)` with each component between `−(n − 1)` and
`n − 1`: `(2n − 1)²` shifts, each evaluated over up to `n²` cells: O(n⁴), which for n ≤ 30 is under a million
basic steps... times constant: fine.

**The inverse view: let the ones vote for shifts.** A 1 at position `a` in the first image lands on a 1 at
position `b` in the second exactly under the shift `b − a`. So:

```text
for every pair (a in ones of img1, b in ones of img2):    count[b − a] += 1
answer = the largest count
```

The count of a shift is precisely its overlap. This costs `k₁ · k₂` for `k₁`, `k₂` ones: the same O(n⁴) in the
worst case, far less for sparse images, and needs no boundary arithmetic.

**Counting "difference vectors"** is a recurring device: pairs of items related by the same offset belong
together. It finds the most common translation between point sets, the number of boomerangs (447, distances),
lines through points (149, slopes), and is the discrete core of **cross-correlation**: the overlap as a
function of the shift is the correlation of the two images, which for large images is computed with FFT.

**Bitmask rows.** Each row fits in a 30-bit integer; a horizontal shift is a bit shift and the overlap of two
rows is a popcount of their AND: the brute force becomes O(n³) word operations.

## Approaches

### 1. For every pair (a one in img1, a one in img2) count the translation that maps one onto the other

**Complexity.** O(k₁·k₂) time for the numbers of ones, at most O(n⁴).

**Choose it when** asked this question.

<!-- code: count_offset_vectors -->

### 2. Try every shift (dx, dy) and count the overlapping ones

**Complexity.** O(n⁴) time, O(1) space.

**Choose it when** the direct definition is preferred.

<!-- code: try_every_shift -->

## The general form

*Group pairs of items by the vector between them:*

- 835 Image Overlap (most common translation).
- 149 Max Points on a Line (slopes from a fixed point).
- 447 Number of Boomerangs (distances from a fixed point).
- 356 Line Reflection, 2001 Number of Pairs of Interchangeable Rectangles (canonical ratios).
- 1 Two Sum (the one-dimensional version: complements).

## Edge cases

- An image with no ones (0).
- Identical images (no shift is best).
- The best shift moving most of one image out of the frame.

## Related problems

- 149 Max Points on a Line, 447 Number of Boomerangs, 836 Rectangle Overlap.
