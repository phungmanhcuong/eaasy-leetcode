class Solution:
    def reductionOperations(self, nums: List[int]) -> int:
        a = sorted(nums)
        ops = level = 0  # level: distinct values below the current one
        for prev, x in zip(a, a[1:]):
            if x != prev:
                level += 1
            ops += level  # this number steps down once per smaller distinct value
        return ops
