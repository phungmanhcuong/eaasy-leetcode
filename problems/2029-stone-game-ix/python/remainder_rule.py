class Solution:
    def stoneGameIX(self, stones: List[int]) -> bool:
        c = [0, 0, 0]  # how many stones have each remainder mod 3
        for s in stones:
            c[s % 3] += 1
        if c[0] % 2 == 0:
            return c[1] >= 1 and c[2] >= 1  # multiples of 3 cancel in pairs; Alice forces Bob to hit 0 mod 3
        return abs(c[1] - c[2]) > 2  # one spare multiple of 3 swaps the turns once
