class Solution:
    def duplicateNumbersXOR(self, nums: List[int]) -> int:
        seen, result = set(), 0
        for x in nums:
            if x in seen:
                result ^= x  # second time we see x
            seen.add(x)
        return result
