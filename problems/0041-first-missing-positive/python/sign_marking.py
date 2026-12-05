class Solution:
    def firstMissingPositive(self, nums: List[int]) -> int:
        n = len(nums)
        # 1. values outside 1..n cannot matter; replace them by n + 1 so that every cell is positive
        for i in range(n):
            if nums[i] <= 0 or nums[i] > n:
                nums[i] = n + 1
        # 2. for each value v in 1..n make the cell at index v - 1 negative: "v is present"
        for i in range(n):
            v = abs(nums[i])
            if v <= n and nums[v - 1] > 0:
                nums[v - 1] = -nums[v - 1]
        # 3. the first cell that stayed positive names the missing value
        for i in range(n):
            if nums[i] > 0:
                return i + 1
        return n + 1
