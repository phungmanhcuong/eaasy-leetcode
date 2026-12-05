class Solution:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        a = sorted(nums)
        half = (len(a) + 1) // 2  # the smaller half goes to even positions
        res = [0] * len(a)
        res[::2], res[1::2] = a[:half], a[half:]
        return res
