class Solution:
    def maxJumps(self, arr: List[int], d: int) -> int:
        n = len(arr)
        best = [1] * n  # most indices visited starting from i
        for i in sorted(range(n), key=arr.__getitem__):  # lower bars first: their answers are ready
            for direction in (-1, 1):
                for step in range(1, d + 1):
                    j = i + direction * step
                    if not 0 <= j < n or arr[j] >= arr[i]:
                        break  # a bar at least as tall blocks this direction
                    best[i] = max(best[i], 1 + best[j])
        return max(best)
