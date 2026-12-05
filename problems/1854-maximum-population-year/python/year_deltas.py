class Solution:
    def maximumPopulation(self, logs: List[List[int]]) -> int:
        delta = [0] * 101  # years 1950..2050
        for birth, death in logs:
            delta[birth - 1950] += 1
            delta[death - 1950] -= 1  # not alive in the death year
        alive = best = 0
        year = 1950
        for i, d in enumerate(delta):
            alive += d
            if alive > best:  # strictly more: keeps the earliest year
                best, year = alive, 1950 + i
        return year
