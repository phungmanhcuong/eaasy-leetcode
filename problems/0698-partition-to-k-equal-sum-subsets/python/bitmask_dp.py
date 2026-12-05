class Solution:
    def canPartitionKSubsets(self, nums: List[int], k: int) -> bool:
        total = sum(nums)
        if total % k:
            return False
        target = total // k
        n = len(nums)
        # fill[mask]: amount in the bucket currently being filled when exactly the numbers in mask are used
        # (completed buckets are emptied: the sum modulo target); -1 if the subset cannot be arranged
        fill = [-1] * (1 << n)
        fill[0] = 0
        for mask in range(1 << n):
            cur = fill[mask]
            if cur < 0:
                continue
            for i in range(n):
                if not mask >> i & 1 and cur + nums[i] <= target:
                    fill[mask | 1 << i] = (cur + nums[i]) % target
        return fill[-1] == 0
