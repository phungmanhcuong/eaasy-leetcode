class Solution:
    def containsNearbyAlmostDuplicate(self, nums: List[int], indexDiff: int, valueDiff: int) -> bool:
        width = valueDiff + 1  # two values in one bucket differ by at most valueDiff
        bucket = {}  # bucket id -> the one value of the window in that bucket
        for i, x in enumerate(nums):
            b = x // width  # Python's // floors, so negative values are numbered correctly
            if b in bucket:
                return True  # same bucket: close enough by construction
            if b - 1 in bucket and x - bucket[b - 1] <= valueDiff:
                return True
            if b + 1 in bucket and bucket[b + 1] - x <= valueDiff:
                return True
            bucket[b] = x
            if i >= indexDiff:
                del bucket[nums[i - indexDiff] // width]  # it leaves the window
        return False
