class Solution:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        return max([(nums[i] - nums[j]) * nums[k]
                    for i in range(n) for j in range(i + 1, n) for k in range(j + 1, n)] + [0])  # 0 if all negative
