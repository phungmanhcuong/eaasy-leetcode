class Solution:
    def findMaxValueOfEquation(self, points: List[List[int]], k: int) -> int:
        window = deque()  # earlier points (x, y - x), with y - x decreasing
        best = -inf
        for x, y in points:
            while window and x - window[0][0] > k:
                window.popleft()  # too far to the left to pair with this or any later point
            if window:
                best = max(best, window[0][1] + y + x)  # (y_i - x_i) + (y_j + x_j)
            while window and window[-1][1] <= y - x:
                window.pop()  # never the best again: this point is newer and at least as good
            window.append((x, y - x))
        return best
