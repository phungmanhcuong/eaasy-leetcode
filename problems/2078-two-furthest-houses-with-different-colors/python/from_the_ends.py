class Solution:
    def maxDistance(self, colors: List[int]) -> int:
        n = len(colors)
        best = 0
        for i, c in enumerate(colors):
            if c != colors[-1]:
                best = max(best, n - 1 - i)  # paired with the last house
            if c != colors[0]:
                best = max(best, i)  # paired with the first house
        return best
