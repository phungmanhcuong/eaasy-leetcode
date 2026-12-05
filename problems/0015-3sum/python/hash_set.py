class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()  # sorting is used only to make equal values neighbours
        res = []
        n = len(nums)
        for i in range(n - 2):
            if nums[i] > 0:
                break
            if i > 0 and nums[i] == nums[i - 1]:
                continue
            seen = set()
            j = i + 1
            while j < n:
                need = -nums[i] - nums[j]
                if need in seen:
                    res.append([nums[i], need, nums[j]])
                    while j + 1 < n and nums[j + 1] == nums[j]:
                        j += 1  # the same third value would repeat the triple
                seen.add(nums[j])
                j += 1
        return res
