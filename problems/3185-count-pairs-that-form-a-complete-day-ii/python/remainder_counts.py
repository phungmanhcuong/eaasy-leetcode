class Solution:
    def countCompleteDayPairs(self, hours: List[int]) -> int:
        seen = [0] * 24  # how many earlier numbers have each remainder
        pairs = 0
        for h in hours:
            r = h % 24
            pairs += seen[(24 - r) % 24]  # remainders that add up to 24 (or 0)
            seen[r] += 1
        return pairs
