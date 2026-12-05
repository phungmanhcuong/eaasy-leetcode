class Solution:
    def shiftDistance(self, s: str, t: str, nextCost: List[int], previousCost: List[int]) -> int:
        fwd, bwd = [0] * 53, [0] * 53  # prefix sums over the alphabet written twice
        for i in range(52):
            fwd[i + 1] = fwd[i] + nextCost[i % 26]  # step from letter i to i + 1
            bwd[i + 1] = bwd[i] + previousCost[(i + 1) % 26]  # step from letter i + 1 back to i
        total = 0
        for x, y in zip(s, t):
            a, b = ord(x) - 97, ord(y) - 97
            up = b if b >= a else b + 26  # forward target, maybe in the second copy
            down = a if a >= b else a + 26  # backward start, maybe in the second copy
            total += min(fwd[up] - fwd[a], bwd[down] - bwd[b])
        return total
