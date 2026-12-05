class Solution:
    def findLHS(self, nums: List[int]) -> int:
        count = Counter(nums)
        # both values must be present: the difference has to be exactly 1
        return max((c + count[x + 1] for x, c in count.items() if x + 1 in count), default=0)
