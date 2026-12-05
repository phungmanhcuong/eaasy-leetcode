class Solution:
    def maximumElementAfterDecrementingAndRearranging(self, arr: List[int]) -> int:
        prev = 0
        for x in sorted(arr):
            prev = min(x, prev + 1)  # can only go down, and must stay within 1 of the previous
        return prev
