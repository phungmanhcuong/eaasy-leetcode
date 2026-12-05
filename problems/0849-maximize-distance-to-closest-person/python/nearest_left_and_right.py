class Solution:
    def maxDistToClosest(self, seats: List[int]) -> int:
        n = len(seats)
        left = [0] * n  # distance to the nearest person at or before i
        last = -n  # "nobody yet": far away
        for i in range(n):
            if seats[i]:
                last = i
            left[i] = i - last
        best = 0
        last = 2 * n
        for i in range(n - 1, -1, -1):
            if seats[i]:
                last = i
            best = max(best, min(left[i], last - i))  # 0 at occupied seats
        return best
