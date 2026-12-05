class Solution:
    def maximumScore(self, nums: List[int], k: int) -> int:
        n = len(nums)
        left = right = k
        low = best = nums[k]  # low: the smallest value in nums[left..right]
        while left > 0 or right < n - 1:
            # grow toward the bigger neighbour: it lowers the minimum the least
            if right == n - 1 or (left > 0 and nums[left - 1] >= nums[right + 1]):
                left -= 1
                low = min(low, nums[left])
            else:
                right += 1
                low = min(low, nums[right])
            best = max(best, low * (right - left + 1))
        return best
