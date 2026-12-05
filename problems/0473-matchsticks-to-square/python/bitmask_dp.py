class Solution:
    def makesquare(self, matchsticks: List[int]) -> bool:
        n = len(matchsticks)
        total = sum(matchsticks)
        if n < 4 or total % 4:
            return False
        side = total // 4
        # fill[mask]: length on the side currently being filled when exactly the sticks in mask are used
        # (-1: this set cannot be arranged into complete sides plus a partial one)
        fill = [-1] * (1 << n)
        fill[0] = 0
        for mask in range(1 << n):
            cur = fill[mask]
            if cur < 0:
                continue
            for i, length in enumerate(matchsticks):
                if not mask >> i & 1 and cur + length <= side:
                    # a full side wraps around to 0: the next stick starts a new side
                    fill[mask | 1 << i] = (cur + length) % side
        return fill[-1] == 0
