class Solution:
    def numberOfPairs(self, nums: List[int]) -> List[int]:
        counts = Counter(nums).values()
        return [sum(c // 2 for c in counts), sum(c % 2 for c in counts)]
