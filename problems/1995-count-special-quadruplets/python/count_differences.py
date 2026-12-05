class Solution:
    def countQuadruplets(self, nums: List[int]) -> int:
        n = len(nums)
        diff = Counter()  # nums[d] - nums[c] for c < d, with c after the current b
        count = 0
        for b in range(n - 3, 0, -1):
            c = b + 1
            for d in range(c + 1, n):
                diff[nums[d] - nums[c]] += 1  # pairs (c, d) now allowed
            for a in range(b):
                count += diff[nums[a] + nums[b]]  # a + b + c = d  is  a + b = d - c
        return count
