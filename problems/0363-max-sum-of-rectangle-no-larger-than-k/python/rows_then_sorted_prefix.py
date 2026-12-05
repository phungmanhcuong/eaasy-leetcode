class Solution:
    def maxSumSubmatrix(self, matrix: List[List[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        best = -inf
        for top in range(m):
            col = [0] * n  # col[c]: sum of column c between rows top and bottom
            for bottom in range(top, m):
                row = matrix[bottom]
                for c in range(n):
                    col[c] += row[c]
                # largest subarray sum of col that does not exceed k
                prefixes = [0]  # sorted prefix sums seen so far
                prefix = 0
                for x in col:
                    prefix += x
                    # an earlier prefix p with prefix - p <= k, that is p >= prefix - k, and p as small as possible
                    i = bisect_left(prefixes, prefix - k)
                    if i < len(prefixes) and prefix - prefixes[i] > best:
                        best = prefix - prefixes[i]
                    insort(prefixes, prefix)
                if best == k:
                    return k  # cannot do better
        return best
