class Solution:
    def divideArray(self, nums: List[int], k: int) -> List[List[int]]:
        a = sorted(nums)
        groups = [a[i:i + 3] for i in range(0, len(a), 3)]
        if any(g[2] - g[0] > k for g in groups):
            return []  # the tightest possible group is still too wide
        return groups
