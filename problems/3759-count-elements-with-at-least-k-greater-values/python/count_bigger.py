class Solution:
    def countElements(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        return sum(1 for x in nums if len(a) - bisect_right(a, x) >= k)  # at least k numbers are bigger
