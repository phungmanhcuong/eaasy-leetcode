class Solution:
    def maxSum(self, nums: List[int], m: int, k: int) -> int:
        count = Counter()  # values inside the window
        total = best = 0
        for i, x in enumerate(nums):
            count[x] += 1
            total += x
            if i >= k:  # the leftmost value falls out
                old = nums[i - k]
                count[old] -= 1
                if count[old] == 0:
                    del count[old]
                total -= old
            if i >= k - 1 and len(count) >= m:
                best = max(best, total)
        return best
