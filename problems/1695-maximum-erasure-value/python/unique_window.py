class Solution:
    def maximumUniqueSubarray(self, nums: List[int]) -> int:
        in_window = set()
        left = total = best = 0
        for x in nums:
            while x in in_window:  # x is already inside: shrink until it leaves
                in_window.remove(nums[left])
                total -= nums[left]
                left += 1
            in_window.add(x)
            total += x
            best = max(best, total)
        return best
