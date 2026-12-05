class Solution:
    def wiggleSort(self, nums: List[int]) -> None:
        ordered = sorted(nums)
        half = (len(nums) + 1) // 2  # size of the smaller half (it gets the extra element)
        # even positions take the smaller half from its top down, odd positions the larger half from its top down
        nums[::2] = ordered[:half][::-1]
        nums[1::2] = ordered[half:][::-1]
