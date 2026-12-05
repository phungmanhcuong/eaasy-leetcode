class Solution:
    def minLights(self, lights: List[int]) -> int:
        n = len(lights)
        diff = [0] * (n + 1)
        for i, v in enumerate(lights):
            if v:
                diff[max(0, i - v)] += 1
                diff[min(n - 1, i + v) + 1] -= 1  # lit from i - v to i + v
        added = lit = dark = 0  # dark: length of the current dark stretch
        for i in range(n + 1):
            if i < n:
                lit += diff[i]
            if i < n and lit == 0:
                dark += 1
            else:
                added += (dark + 2) // 3  # one new bulb lights 3 spots
                dark = 0
        return added
