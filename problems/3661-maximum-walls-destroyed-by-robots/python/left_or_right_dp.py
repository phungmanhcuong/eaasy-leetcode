class Solution:
    def maxWalls(self, robots: List[int], distance: List[int], walls: List[int]) -> int:
        pairs = sorted(zip(robots, distance))
        w = sorted(walls)
        n = len(pairs)

        def count(lo: int, hi: int) -> int:
            """Walls with lo <= position <= hi."""
            return max(0, bisect_right(w, hi) - bisect_left(w, lo))

        left, right = [], []  # range each robot covers shooting left / right
        for t, (p, d) in enumerate(pairs):
            prev = pairs[t - 1][0] + 1 if t else -inf  # bullets stop before a robot
            nxt = pairs[t + 1][0] - 1 if t + 1 < n else inf
            left.append((max(p - d, prev), p))
            right.append((p, min(p + d, nxt)))
        go_left, go_right = count(*left[0]), count(*right[0])  # best totals by this robot's direction
        for t in range(1, n):
            here = count(*left[t])
            overlap = count(max(right[t - 1][0], left[t][0]), min(right[t - 1][1], left[t][1]))
            go_left, go_right = (max(go_left + here, go_right + here - overlap),  # shared walls once
                                 max(go_left, go_right) + count(*right[t]))
        return max(go_left, go_right)
