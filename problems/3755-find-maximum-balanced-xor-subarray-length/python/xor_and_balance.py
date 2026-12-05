class Solution:
    def maxBalancedSubarray(self, nums: List[int]) -> int:
        first = {(0, 0): -1}  # (running XOR, evens - odds) -> first index
        x = bal = best = 0
        for i, v in enumerate(nums):
            x ^= v
            bal += 1 if v % 2 == 0 else -1
            if (x, bal) in first:
                best = max(best, i - first[(x, bal)])  # same state: XOR 0 and balanced in between
            else:
                first[(x, bal)] = i
        return best
