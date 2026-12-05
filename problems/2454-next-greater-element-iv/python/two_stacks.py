class Solution:
    def secondGreaterElement(self, nums: List[int]) -> List[int]:
        res = [-1] * len(nums)
        first, second = [], []  # waiting for the first / the second bigger number
        for i, x in enumerate(nums):
            while second and nums[second[-1]] < x:
                res[second.pop()] = x  # this is their second bigger number
            moving = []
            while first and nums[first[-1]] < x:
                moving.append(first.pop())  # this is their first bigger number
            second.extend(reversed(moving))  # keep their order so `second` stays sorted
            first.append(i)
        return res
