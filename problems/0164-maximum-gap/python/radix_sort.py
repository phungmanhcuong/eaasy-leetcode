class Solution:
    def maximumGap(self, nums: List[int]) -> int:
        if len(nums) < 2:
            return 0
        a = nums
        for shift in range(0, 32, 8):  # one byte per pass, lowest first (values are non-negative)
            buckets = [[] for _ in range(256)]
            for x in a:  # in order, so that the pass is stable
                buckets[(x >> shift) & 0xFF].append(x)
            a = [x for bucket in buckets for x in bucket]
        return max(a[i] - a[i - 1] for i in range(1, len(a)))
