class Solution:
    def findKOr(self, nums: List[int], k: int) -> int:
        # keep each bit that at least k numbers have
        return sum(1 << b for b in range(31) if sum(x >> b & 1 for x in nums) >= k)
