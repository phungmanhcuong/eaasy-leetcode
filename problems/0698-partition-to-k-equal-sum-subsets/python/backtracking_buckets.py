class Solution:
    def canPartitionKSubsets(self, nums: List[int], k: int) -> bool:
        total = sum(nums)
        if total % k:
            return False
        target = total // k
        nums = sorted(nums, reverse=True)  # decreasing: large numbers fail early
        if nums[0] > target:
            return False
        n = len(nums)
        used = [False] * n

        def fill(buckets: int, cur: int, start: int) -> bool:
            """Fill `buckets` more buckets; the current one holds `cur` and takes numbers from `start` on."""
            if buckets == 1:
                return True  # the remaining numbers necessarily add up to the target
            if cur == target:
                return fill(buckets - 1, 0, 0)
            for i in range(start, n):
                if used[i] or cur + nums[i] > target:
                    continue
                if i > start and nums[i] == nums[i - 1] and not used[i - 1]:
                    continue  # an equal number was just rejected in this position
                used[i] = True
                if fill(buckets, cur + nums[i], i + 1):
                    return True
                used[i] = False
                if cur == 0:
                    return False  # the largest unused number must go into some bucket: it failed in an empty one
            return False

        return fill(k, 0, 0)
