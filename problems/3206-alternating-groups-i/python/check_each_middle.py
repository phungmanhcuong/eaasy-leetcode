class Solution:
    def numberOfAlternatingGroups(self, colors: List[int]) -> int:
        n = len(colors)
        # colors[i - 1] wraps to the end for i = 0
        return sum(1 for i in range(n) if colors[i] != colors[i - 1] and colors[i] != colors[(i + 1) % n])
