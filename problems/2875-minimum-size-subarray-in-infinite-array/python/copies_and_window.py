class Solution:
    def minSizeSubarray(self, nums: List[int], target: int) -> int:
        n = len(nums)
        copies, rest = divmod(target, sum(nums))  # whole rounds, and what is left for part of a round
        if rest == 0:
            return copies * n
        best = inf
        total = left = 0
        for right in range(2 * n):  # nums + nums covers every wrap-around window
            total += nums[right % n]
            while total > rest:
                total -= nums[left % n]
                left += 1
            if total == rest:
                best = min(best, right - left + 1)
        return -1 if best == inf else copies * n + best
