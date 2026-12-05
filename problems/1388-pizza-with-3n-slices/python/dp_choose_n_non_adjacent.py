class Solution:
    def maxSizeSlices(self, slices: List[int]) -> int:
        n = len(slices) // 3

        def best(line: List[int]) -> int:
            """Most total size choosing exactly n slices from a line, no two next to each other."""
            prev2 = [0] + [-inf] * n  # results up to two positions back
            prev1 = [0] + [-inf] * n  # results up to one position back
            for x in line:
                cur = [0] + [max(prev1[k], prev2[k - 1] + x) for k in range(1, n + 1)]  # skip it, or take it
                prev2, prev1 = prev1, cur
            return prev1[n]

        # on a circle the first and last slices touch: leave out one of them
        return max(best(slices[:-1]), best(slices[1:]))
