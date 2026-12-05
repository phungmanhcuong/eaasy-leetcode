class Solution:
    def minimumDistance(self, nums: List[int]) -> int:
        where = defaultdict(list)
        for i, x in enumerate(nums):
            where[x].append(i)
        best = min((2 * (p[t + 2] - p[t]) for p in where.values() for t in range(len(p) - 2)), default=-1)
        return best  # |i-j| + |j-k| + |k-i| = 2 * (k - i)
