class Solution:
    def flipAndInvertImage(self, image: List[List[int]]) -> List[List[int]]:
        for row in image:
            lo, hi = 0, len(row) - 1
            while lo < hi:
                if row[lo] == row[hi]:  # equal bits: swapping does nothing, inverting flips both
                    row[lo] ^= 1
                    row[hi] ^= 1
                # different bits: swap and invert cancel out
                lo += 1
                hi -= 1
            if lo == hi:
                row[lo] ^= 1  # the middle bit of an odd row is only inverted
        return image
