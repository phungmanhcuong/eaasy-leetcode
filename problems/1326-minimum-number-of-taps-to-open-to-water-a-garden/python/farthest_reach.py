class Solution:
    def minTaps(self, n: int, ranges: List[int]) -> int:
        reach = [0] * (n + 1)  # reach[x]: farthest point covered by a tap whose area starts at x
        for i, r in enumerate(ranges):
            left = max(0, i - r)
            reach[left] = max(reach[left], min(n, i + r))
        taps = covered_to = farthest = 0  # the chosen taps water [0, covered_to]
        for x in range(n):
            farthest = max(farthest, reach[x])
            if farthest <= x:
                return -1  # nothing waters the stretch just after x
            if x == covered_to:
                taps += 1  # open the tap that reaches farthest
                covered_to = farthest
        return taps
