class Solution:
    def largestCombination(self, candidates: List[int]) -> int:
        # all numbers with a given bit keep that bit in their AND
        return max(sum(x >> bit & 1 for x in candidates) for bit in range(24))
