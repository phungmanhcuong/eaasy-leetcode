class Solution:
    def maxTurbulenceSize(self, arr: List[int]) -> int:
        up = down = best = 1  # longest turbulent subarray ending here whose last step went up / down
        for prev, cur in zip(arr, arr[1:]):
            if cur > prev:
                up, down = down + 1, 1  # a rise continues a run that ended with a fall
            elif cur < prev:
                up, down = 1, up + 1
            else:
                up = down = 1  # equal neighbours end every run
            best = max(best, up, down)
        return best
