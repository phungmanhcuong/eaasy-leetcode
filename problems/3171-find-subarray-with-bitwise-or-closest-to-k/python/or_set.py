class Solution:
    def minimumDifference(self, nums: List[int], k: int) -> int:
        ending = set()  # ORs of all subarrays ending at the current position
        best = inf
        for x in nums:
            ending = {v | x for v in ending} | {x}  # extend each subarray by x, or start a new one
            best = min(best, min(abs(k - v) for v in ending))
        return best
