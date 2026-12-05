class Solution:
    def minMoves(self, nums: List[int], k: int) -> int:
        q = []  # position of each one minus how many ones come before it
        for i, x in enumerate(nums):
            if x:
                q.append(i - len(q))  # ones side by side get equal values
        prefix = [0, *accumulate(q)]
        best = inf
        for start in range(len(q) - k + 1):
            mid = start + k // 2  # move everyone toward the median
            median = q[mid]
            left = median * (mid - start) - (prefix[mid] - prefix[start])
            right = (prefix[start + k] - prefix[mid + 1]) - median * (start + k - mid - 1)
            best = min(best, left + right)
        return best
