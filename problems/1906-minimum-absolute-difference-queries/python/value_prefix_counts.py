class Solution:
    def minDifference(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        count = [[0] * 101]  # count[i][v]: copies of v among nums[:i]
        for x in nums:
            row = count[-1][:]
            row[x] += 1
            count.append(row)
        res = []
        for l, r in queries:
            present = [v for v in range(1, 101) if count[r + 1][v] > count[l][v]]  # in increasing order
            gaps = [b - a for a, b in zip(present, present[1:])]
            res.append(min(gaps) if gaps else -1)  # -1: only one distinct value
        return res
