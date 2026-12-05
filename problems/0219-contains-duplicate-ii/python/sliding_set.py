class Solution:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        window = set()  # the values at the last k indices
        for i, x in enumerate(nums):
            if i > k:
                window.remove(nums[i - k - 1])  # that index is now more than k behind
            if x in window:
                return True  # the same value occurs within the last k indices
            window.add(x)
        return False
