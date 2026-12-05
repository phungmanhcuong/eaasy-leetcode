class Solution:
    def resilientSubarray(self, nums: List[int], k: int) -> int:
        best, i, n = 1, 0, len(nums)
        while i < n:
            r = nums[i] % k
            j = i
            while j < n and nums[j] % k == r:
                j += 1  # the run of equal remainders is nums[i:j]
            step = k // gcd(r, k)  # L - 1 must be a multiple of this (r = 0 gives step 1)
            best = max(best, 1 + (j - i - 1) // step * step)
            i = j
        return best
