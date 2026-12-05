class Solution:
    def maxSubarraySum(self, nums: List[int], k: int) -> int:
        def divide(x: int) -> int:  # round toward zero
            return x // k if x >= 0 else -((-x) // k)

        def kadane(arr: List[int]) -> float:
            best, cur = -inf, 0
            for x in arr:
                cur = max(cur, 0) + x
                best = max(best, cur)
            return best

        best = -inf
        for change in (lambda x: x * k, divide):
            before = inside = after = -inf  # summed subarray ends here: before / inside / after the changed part
            for x in nums:
                before, inside, after = (max(0, before) + x,
                                         max(0, before, inside) + change(x),
                                         max(inside, after) + x)
                best = max(best, inside, after)
        if len(nums) >= 2:  # the changed part can sit outside a subarray that is not the whole array
            best = max(best, kadane(nums[:-1]), kadane(nums[1:]))
        return best
