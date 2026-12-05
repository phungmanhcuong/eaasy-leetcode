class Solution:
    def countPoints(self, rings: str) -> int:
        colors = defaultdict(set)
        for i in range(0, len(rings), 2):
            colors[rings[i + 1]].add(rings[i])
        return sum(len(c) == 3 for c in colors.values())  # all three colors
