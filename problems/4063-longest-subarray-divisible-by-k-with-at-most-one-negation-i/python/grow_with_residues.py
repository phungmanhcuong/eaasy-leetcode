class Solution:
    def longestSubarray(self, nums: List[int], k: int) -> int:
        n, best = len(nums), 0
        for i in range(n):
            twice, total = set(), 0  # 2x mod k for the elements inside
            for j in range(i, n):
                total += nums[j]
                twice.add(2 * nums[j] % k)
                r = total % k
                if r == 0 or r in twice:  # divisible now, or after negating one element
                    best = max(best, j - i + 1)
        return best
