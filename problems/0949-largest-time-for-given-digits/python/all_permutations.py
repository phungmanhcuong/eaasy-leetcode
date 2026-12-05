class Solution:
    def largestTimeFromDigits(self, arr: List[int]) -> str:
        best = -1  # minutes since midnight
        for a, b, c, d in permutations(arr):
            hours, minutes = a * 10 + b, c * 10 + d
            if hours < 24 and minutes < 60:
                best = max(best, hours * 60 + minutes)
        return "" if best < 0 else f"{best // 60:02d}:{best % 60:02d}"
