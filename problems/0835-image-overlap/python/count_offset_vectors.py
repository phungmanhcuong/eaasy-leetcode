class Solution:
    def largestOverlap(self, img1: List[List[int]], img2: List[List[int]]) -> int:
        n = len(img1)
        ones1 = [(r, c) for r in range(n) for c in range(n) if img1[r][c]]
        ones2 = [(r, c) for r in range(n) for c in range(n) if img2[r][c]]
        # the shift that maps a one of img1 onto a one of img2; equal shifts overlap together
        count = Counter((r2 - r1, c2 - c1) for r1, c1 in ones1 for r2, c2 in ones2)
        return max(count.values(), default=0)
