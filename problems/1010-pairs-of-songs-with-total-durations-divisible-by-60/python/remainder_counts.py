class Solution:
    def numPairsDivisibleBy60(self, time: List[int]) -> int:
        seen = [0] * 60  # seen[r]: earlier songs with duration % 60 == r
        pairs = 0
        for t in time:
            r = t % 60
            pairs += seen[(60 - r) % 60]  # the partner supplies what is missing to 60; 0 pairs with 0
            seen[r] += 1
        return pairs
