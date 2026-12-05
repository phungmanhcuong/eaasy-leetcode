class Solution:
    def countMajoritySubarrays(self, nums: List[int], target: int) -> int:
        count = 0
        for i in range(len(nums)):
            hits = 0
            for j in range(i, len(nums)):
                hits += nums[j] == target
                count += 2 * hits > j - i + 1  # more than half
        return count
