class Solution:
    def minSideJumps(self, obstacles: List[int]) -> int:
        jumps = [1, 0, 1]  # the frog starts in lane 2 (index 1)
        for rock in obstacles[1:]:
            blocked = rock - 1  # -1 means no obstacle here
            if blocked >= 0:
                jumps[blocked] = inf  # nobody can stand on a rock
            best = min(jumps)
            for lane in range(3):
                if lane != blocked:
                    jumps[lane] = min(jumps[lane], best + 1)  # side jump from the best lane
        return min(jumps)
