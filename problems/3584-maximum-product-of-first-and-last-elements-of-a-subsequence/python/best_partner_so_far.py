class Solution:
    def maximumProduct(self, nums: List[int], m: int) -> int:
        best, hi, lo = -inf, -inf, inf  # hi / lo: largest and smallest first number allowed so far
        for j in range(m - 1, len(nums)):
            i = j - m + 1  # the newest index that is far enough back
            hi, lo = max(hi, nums[i]), min(lo, nums[i])
            best = max(best, hi * nums[j], lo * nums[j])  # a sign flip may favour the smallest
        return best
