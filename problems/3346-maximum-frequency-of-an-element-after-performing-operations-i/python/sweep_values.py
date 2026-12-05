class Solution:
    def maxFrequency(self, nums: List[int], k: int, numOperations: int) -> int:
        size = max(nums) + k + 2
        count = [0] * size
        for x in nums:
            count[x] += 1
        pre = [0] + list(accumulate(count))  # pre[v]: how many numbers are below v
        best = 0
        for v in range(1, size):  # the target value
            lo, hi = max(0, v - k), min(size - 1, v + k)
            near = pre[hi + 1] - pre[lo]  # numbers that can reach v
            best = max(best, count[v] + min(numOperations, near - count[v]))
        return best
