class Solution:
    def maxDistance(self, arrays: List[List[int]]) -> int:
        best = 0
        for i, a in enumerate(arrays):
            for j, b in enumerate(arrays):
                if i != j:
                    best = max(best, b[-1] - a[0])  # largest of b minus smallest of a
        return best
