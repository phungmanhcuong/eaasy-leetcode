class Solution:
    def minPatches(self, nums: List[int], n: int) -> int:
        miss = 1  # every sum in [1, miss) can be formed; miss is the smallest that might not
        i = 0
        patches = 0
        while miss <= n:
            if i < len(nums) and nums[i] <= miss:
                miss += nums[i]  # sums [1, miss) plus this number cover [1, miss + nums[i])
                i += 1
            else:
                miss += miss  # patch with miss itself: the range doubles
                patches += 1
        return patches
