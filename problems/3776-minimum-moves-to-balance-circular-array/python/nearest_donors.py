class Solution:
    def minMoves(self, balance: List[int]) -> int:
        n = len(balance)
        if sum(balance) < 0:
            return -1  # not enough in total
        neg = next((i for i, v in enumerate(balance) if v < 0), -1)
        if neg == -1:
            return 0
        need, moves, d = -balance[neg], 0, 1
        while need > 0:  # closest spots first
            a, b = (neg - d) % n, (neg + d) % n
            have = balance[a] + (balance[b] if b != a else 0)  # the two spots at distance d (one if they meet)
            take = min(need, have)
            moves += take * d
            need -= take
            d += 1
        return moves
