class Solution:
    def countNicePairs(self, nums: List[int]) -> int:
        seen = Counter()  # key -> how many numbers so far had it
        pairs = 0
        for x in nums:
            key = x - int(str(x)[::-1])  # nice pairs are exactly pairs with equal keys
            pairs += seen[key]
            seen[key] += 1
        return pairs % 1_000_000_007
