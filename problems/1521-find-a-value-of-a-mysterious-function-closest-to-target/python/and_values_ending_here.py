class Solution:
    def closestToTarget(self, arr: List[int], target: int) -> int:
        ending = set()  # AND values of subarrays ending at the current index
        best = inf
        for x in arr:
            ending = {v & x for v in ending} | {x}  # extend each earlier subarray by x, or start at x
            best = min(best, min(abs(v - target) for v in ending))
        return best
