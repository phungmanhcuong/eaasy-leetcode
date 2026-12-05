class Solution:
    def numPairsDivisibleBy60(self, time: List[int]) -> int:
        count = Counter(t % 60 for t in time)
        pairs = count[0] * (count[0] - 1) // 2 + count[30] * (count[30] - 1) // 2  # within one bucket
        return pairs + sum(count[r] * count[60 - r] for r in range(1, 30))  # across two different buckets
