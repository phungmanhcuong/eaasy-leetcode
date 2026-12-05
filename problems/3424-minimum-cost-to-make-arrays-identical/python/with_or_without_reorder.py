class Solution:
    def minCost(self, arr: List[int], brr: List[int], k: int) -> int:
        direct = sum(abs(a - b) for a, b in zip(arr, brr))
        reordered = k + sum(abs(a - b) for a, b in zip(sorted(arr), sorted(brr)))  # match smallest with smallest
        return min(direct, reordered)
