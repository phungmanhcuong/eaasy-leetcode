class Solution:
    def kthSmallest(self, mat: List[List[int]], k: int) -> int:
        sums = [0]
        for row in mat:
            # every way to extend a kept sum with this row; only the k smallest can matter
            sums = sorted(s + x for s in sums for x in row)[:k]
        return sums[k - 1]
