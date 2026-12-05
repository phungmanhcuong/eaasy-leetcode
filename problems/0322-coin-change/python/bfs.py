class Solution:
    def coinChange(self, coins: List[int], amount: int) -> int:
        if amount == 0:
            return 0
        seen = [False] * (amount + 1)
        seen[0] = True
        level = [0]
        used = 0
        while level:
            used += 1  # every amount reached in this round needs `used` coins
            nxt = []
            for a in level:
                for coin in coins:
                    b = a + coin
                    if b == amount:
                        return used
                    if b < amount and not seen[b]:
                        seen[b] = True
                        nxt.append(b)
            level = nxt
        return -1
