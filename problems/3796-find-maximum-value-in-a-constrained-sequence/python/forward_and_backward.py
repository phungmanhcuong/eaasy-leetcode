class Solution:
    def findMaxVal(self, n: int, restrictions: List[List[int]], diff: List[int]) -> int:
        limit = [inf] * n
        limit[0] = 0  # the sequence starts at 0
        for idx, cap in restrictions:
            limit[idx] = min(limit[idx], cap)
        for i in range(1, n):
            limit[i] = min(limit[i], limit[i - 1] + diff[i - 1])  # what the left neighbour allows
        for i in range(n - 2, -1, -1):
            limit[i] = min(limit[i], limit[i + 1] + diff[i])  # what the right neighbour allows
        return max(limit)
