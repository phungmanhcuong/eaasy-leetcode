class Solution:
    def minimumDeletions(self, nums: List[int]) -> int:
        n = len(nums)
        a, b = nums.index(min(nums)), nums.index(max(nums))
        i, j = min(a, b), max(a, b)
        # both from the front, both from the back, or the left one from the front and the right one from the back
        return min(j + 1, n - i, i + 1 + n - j)
