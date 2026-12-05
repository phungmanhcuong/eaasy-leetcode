class Solution:
    def circularGameLosers(self, n: int, k: int) -> List[int]:
        got = [False] * n
        pos, turn = 0, 1
        while not got[pos]:
            got[pos] = True
            pos = (pos + turn * k) % n  # on turn i the ball moves i * k places
            turn += 1
        return [i + 1 for i in range(n) if not got[i]]  # friends are numbered from 1
