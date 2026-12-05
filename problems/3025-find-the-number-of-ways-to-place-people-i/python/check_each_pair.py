class Solution:
    def numberOfPairs(self, points: List[List[int]]) -> int:
        count = 0
        for i, (ax, ay) in enumerate(points):
            for j, (bx, by) in enumerate(points):
                if i == j or ax > bx or ay < by:
                    continue  # A must be left of (or above) B and not lower
                if not any(t not in (i, j) and ax <= cx <= bx and by <= cy <= ay
                           for t, (cx, cy) in enumerate(points)):  # nothing else in the rectangle
                    count += 1
        return count
