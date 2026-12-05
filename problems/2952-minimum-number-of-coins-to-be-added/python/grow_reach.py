class Solution:
    def minimumAddedCoins(self, coins: List[int], target: int) -> int:
        c = sorted(coins)
        reach = added = i = 0  # every sum from 1 to reach can be made
        while reach < target:
            if i < len(c) and c[i] <= reach + 1:
                reach += c[i]  # this coin fills in reach + 1 .. reach + coin
                i += 1
            else:
                reach += reach + 1  # add a coin of value reach + 1
                added += 1
        return added
