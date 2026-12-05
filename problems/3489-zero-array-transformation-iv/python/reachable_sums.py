class Solution:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        reach = [1] * len(nums)  # bit s set: some covering queries add up to s
        left = sum(1 for x in nums if x > 0)  # indexes that cannot reach their value yet
        if left == 0:
            return 0
        for k, (l, r, val) in enumerate(queries):
            for i in range(l, r + 1):
                goal = nums[i]
                if reach[i] >> goal & 1:
                    continue  # already done
                reach[i] |= (reach[i] << val) & ((1 << (goal + 1)) - 1)  # each query used once
                if reach[i] >> goal & 1:
                    left -= 1
            if left == 0:
                return k + 1
        return -1
