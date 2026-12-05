class Solution:
    def maxAbsValExpr(self, arr1: List[int], arr2: List[int]) -> int:
        best = 0
        for s1 in (1, -1):
            for s2 in (1, -1):
                # one fixed way of opening the absolute values
                values = [s1 * a + s2 * b + i for i, (a, b) in enumerate(zip(arr1, arr2))]
                best = max(best, max(values) - min(values))
        return best
