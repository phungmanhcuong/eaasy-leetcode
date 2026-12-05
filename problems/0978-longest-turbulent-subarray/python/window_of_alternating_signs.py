class Solution:
    def maxTurbulenceSize(self, arr: List[int]) -> int:
        def sign(i: int) -> int:
            return (arr[i] > arr[i - 1]) - (arr[i] < arr[i - 1])

        best = 1
        start = 0  # first index of the current turbulent window
        for i in range(1, len(arr)):
            s = sign(i)
            if s == 0:
                start = i  # nothing containing this pair is turbulent
            elif i >= 2 and sign(i - 1) == s:
                start = i - 1  # same direction twice: only the last pair can be kept
            best = max(best, i - start + 1)
        return best
