class Solution:
    def canPartition(self, nums: List[int]) -> bool:
        total = sum(nums)
        if total % 2:
            return False
        bits = 1  # bit t is set when total t is reachable
        for x in nums:
            bits |= bits << x  # every reachable total, with and without x
        return bits >> (total // 2) & 1 == 1
