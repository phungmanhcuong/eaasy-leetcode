class Solution:
    def findErrorNums(self, nums: List[int]) -> List[int]:
        n = len(nums)
        diff = sum(nums) - n * (n + 1) // 2  # duplicate - missing
        sq_diff = sum(x * x for x in nums) - n * (n + 1) * (2 * n + 1) // 6  # duplicate^2 - missing^2
        total = sq_diff // diff  # duplicate + missing, because d^2 - m^2 = (d - m)(d + m)
        return [(total + diff) // 2, (total - diff) // 2]
