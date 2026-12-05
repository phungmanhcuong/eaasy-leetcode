class Solution:
    def maxSum(self, nums: List[int], k: int, mul: int) -> int:
        top = sorted(nums, reverse=True)[:k]  # the k largest
        return sum(x * max(1, mul - t) for t, x in enumerate(top))  # multiply only when it beats adding as is
