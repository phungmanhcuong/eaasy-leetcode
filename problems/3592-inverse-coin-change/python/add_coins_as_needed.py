class Solution:
    def findCoins(self, numWays: List[int]) -> List[int]:
        n = len(numWays)
        ways = [1] + [0] * n  # ways[a]: ways to make a with the coins found so far
        coins = []
        for a in range(1, n + 1):
            want = numWays[a - 1]
            if want == ways[a] + 1:  # one extra way: a itself must be a coin
                coins.append(a)
                for x in range(a, n + 1):
                    ways[x] += ways[x - a]  # add the coin to the counts
            elif want != ways[a]:
                return []  # no coin set gives these counts
        return coins
