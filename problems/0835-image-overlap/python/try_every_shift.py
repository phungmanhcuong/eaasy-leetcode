class Solution:
    def largestOverlap(self, img1: List[List[int]], img2: List[List[int]]) -> int:
        n = len(img1)
        best = 0
        for dr in range(-(n - 1), n):
            for dc in range(-(n - 1), n):
                overlap = 0
                for r in range(max(0, -dr), min(n, n - dr)):
                    row1, row2 = img1[r], img2[r + dr]  # img1 moved by (dr, dc)
                    for c in range(max(0, -dc), min(n, n - dc)):
                        if row1[c] and row2[c + dc]:
                            overlap += 1
                if overlap > best:
                    best = overlap
        return best
