class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        n = len(temperatures)
        res = [0] * n
        for i in range(n - 2, -1, -1):
            j = i + 1  # candidate for the first warmer day
            while temperatures[j] <= temperatures[i] and res[j] > 0:
                j += res[j]  # not warm enough: skip to the first day warmer than j
            if temperatures[j] > temperatures[i]:
                res[i] = j - i
            # otherwise no warmer day exists: res[i] stays 0
        return res
