class Solution:
    def maximumSubarraySum(self, nums: List[int], k: int) -> int:
        best_before = {}  # value -> smallest prefix sum just before a copy of it
        prefix = 0  # sum of the numbers before x
        best = -inf
        for x in nums:
            best_before[x] = min(best_before.get(x, inf), prefix)  # a subarray could start here
            prefix += x
            for start in (x - k, x + k):
                if start in best_before:
                    best = max(best, prefix - best_before[start])  # from that start up to here
        return 0 if best == -inf else best
