class Solution:
    def maxDistToClosest(self, seats: List[int]) -> int:
        best = 0
        last = -1  # index of the last occupied seat seen
        for i, taken in enumerate(seats):
            if taken:
                if last < 0:
                    best = i  # empty seats before the first person: sit at the very start
                else:
                    best = max(best, (i - last) // 2)  # sit in the middle of the gap
                last = i
        return max(best, len(seats) - 1 - last)  # empty seats after the last person: sit at the very end
