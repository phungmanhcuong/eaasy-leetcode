class Solution:
    def maxHeight(self, cuboids: List[List[int]]) -> int:
        c = sorted(sorted(box) for box in cuboids)  # each box: largest side as height; then sort the boxes
        best = []  # best[i]: tallest stack whose lowest box is c[i]
        for i, (a, b, h) in enumerate(c):
            below = [best[j] for j in range(i) if c[j][0] <= a and c[j][1] <= b and c[j][2] <= h]  # j fits on i
            best.append(h + max(below, default=0))
        return max(best)
