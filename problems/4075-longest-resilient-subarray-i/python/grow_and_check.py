class Solution:
    def resilientSubarray(self, nums: List[int], k: int) -> int:
        n, best = len(nums), 1  # one element always works
        for i in range(n):
            r, total = nums[i] % k, 0
            for j in range(i, n):
                if nums[j] % k != r:
                    break  # every element must share the remainder r
                total += nums[j]
                if total % k == r:  # and so must the whole sum
                    best = max(best, j - i + 1)
        return best
