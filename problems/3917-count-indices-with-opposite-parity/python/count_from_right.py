class Solution:
    def countOppositeParity(self, nums: List[int]) -> List[int]:
        seen = [0, 0]  # even and odd numbers to the right
        ans = [0] * len(nums)
        for i in range(len(nums) - 1, -1, -1):
            p = nums[i] % 2
            ans[i] = seen[1 - p]  # the other parity
            seen[p] += 1
        return ans
