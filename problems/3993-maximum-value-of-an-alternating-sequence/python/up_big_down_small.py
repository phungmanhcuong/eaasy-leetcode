class Solution:
    def maximumValue(self, n: int, s: int, m: int) -> int:
        best, steps = s, n - 1
        up_first = steps if steps % 2 else steps - 1  # last step is up: an odd number of steps
        if up_first >= 1:
            best = max(best, s + (up_first + 1) // 2 * m - up_first // 2)  # up by m, down by 1, ...
        down_first = steps if steps % 2 == 0 else steps - 1  # last step is up: an even number of steps
        if down_first >= 2:
            best = max(best, s + down_first // 2 * (m - 1))  # down by 1, up by m, ...
        return best
