class Solution:
    def nextPermutation(self, nums: List[int]) -> None:
        n = len(nums)
        # 1. the pivot: the last position whose value is smaller than its right neighbour
        i = n - 2
        while i >= 0 and nums[i] >= nums[i + 1]:
            i -= 1
        if i >= 0:
            # 2. the smallest value in the tail that is larger than the pivot: the rightmost such one
            j = n - 1
            while nums[j] <= nums[i]:
                j -= 1
            nums[i], nums[j] = nums[j], nums[i]
        # 3. the tail is still falling: reversing it gives its smallest arrangement
        lo, hi = i + 1, n - 1
        while lo < hi:
            nums[lo], nums[hi] = nums[hi], nums[lo]
            lo += 1
            hi -= 1
