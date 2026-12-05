class Solution:
    def numberOfPairs(self, points: List[List[int]]) -> int:
        p = sorted(points, key=lambda q: (q[0], -q[1]))  # by x, then higher y first
        count = 0
        for i, (_, ay) in enumerate(p):  # A = p[i]
            highest = -inf  # highest y among accepted points so far
            for _, y in p[i + 1:]:
                if y <= ay and y > highest:  # not above A, and nothing seen blocks it
                    count += 1
                    highest = y
        return count
