class Solution:
    def numIdenticalPairs(self, nums: List[int]) -> int:
        seen = Counter()
        pairs = 0
        for x in nums:
            pairs += seen[x]  # pairs with every equal number before it
            seen[x] += 1
        return pairs
