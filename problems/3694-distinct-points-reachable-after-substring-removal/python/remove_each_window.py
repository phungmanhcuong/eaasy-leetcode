class Solution:
    def distinctPoints(self, s: str, k: int) -> int:
        dx = {"R": 1, "L": -1}
        dy = {"U": 1, "D": -1}
        px = [0, *accumulate(dx.get(c, 0) for c in s)]  # prefix sums of the moves
        py = [0, *accumulate(dy.get(c, 0) for c in s)]
        n = len(s)
        return len({(px[n] - (px[i + k] - px[i]), py[n] - (py[i + k] - py[i]))  # minus the removed window
                    for i in range(n - k + 1)})
