class Solution:
    def countTrapezoids(self, points: List[List[int]]) -> int:
        mod = 10**9 + 7
        total = seen = 0  # seen: pairs on the heights handled so far
        for c in Counter(y for _, y in points).values():
            pairs = c * (c - 1) // 2  # ways to pick a side on this height
            total += pairs * seen  # pair it with every earlier height
            seen += pairs
        return total % mod
