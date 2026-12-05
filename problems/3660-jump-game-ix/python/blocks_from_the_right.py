class Solution:
    def maxValue(self, nums: List[int]) -> List[int]:
        n = len(nums)
        pre_max = list(accumulate(nums, max))
        suf_min = list(accumulate(reversed(nums), min))[::-1]
        ans = [0] * n
        ans[-1] = pre_max[-1]
        for i in range(n - 2, -1, -1):
            # a bigger value before i can jump to a smaller value after i: the two sides join
            ans[i] = ans[i + 1] if pre_max[i] > suf_min[i + 1] else pre_max[i]
        return ans
