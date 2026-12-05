class Solution:
    def maximumSegmentSum(self, nums: List[int], removeQueries: List[int]) -> List[int]:
        n = len(nums)
        parent = list(range(n))
        total = [0] * n  # segment sum, stored at the root
        present = [False] * n

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        res, best = [0] * n, 0
        for q in range(n - 1, -1, -1):  # undo the removals from the last one
            res[q] = best  # the answer after removal q = the state before adding it back
            i = removeQueries[q]
            present[i], total[i] = True, nums[i]
            for j in (i - 1, i + 1):
                if 0 <= j < n and present[j]:
                    ri, rj = find(i), find(j)
                    parent[ri] = rj
                    total[rj] += total[ri]
            best = max(best, total[find(i)])
        return res
