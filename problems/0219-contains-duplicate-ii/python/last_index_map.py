class Solution:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        last = {}  # value -> index of its latest occurrence
        for i, x in enumerate(nums):
            if x in last and i - last[x] <= k:
                return True
            last[x] = i  # the nearest earlier copy for anything that follows
        return False
