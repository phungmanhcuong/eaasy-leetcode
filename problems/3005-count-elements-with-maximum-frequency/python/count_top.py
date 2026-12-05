class Solution:
    def maxFrequencyElements(self, nums: List[int]) -> int:
        counts = Counter(nums).values()
        top = max(counts)
        return sum(c for c in counts if c == top)  # every copy of a most-frequent value
