class Solution:
    def eliminateMaximum(self, dist: List[int], speed: List[int]) -> int:
        arrive = sorted(-(-d // s) for d, s in zip(dist, speed))  # the minute each monster arrives (rounded up)
        for i, t in enumerate(arrive):
            if t <= i:
                return i  # the weapon is only ready again at minute i: too late
        return len(arrive)
