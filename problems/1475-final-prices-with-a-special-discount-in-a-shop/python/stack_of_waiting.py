class Solution:
    def finalPrices(self, prices: List[int]) -> List[int]:
        res = prices[:]
        waiting = []  # items that have not found their discount yet
        for i, p in enumerate(prices):
            while waiting and prices[waiting[-1]] >= p:
                res[waiting.pop()] -= p  # item i is the first later item that is not more expensive
            waiting.append(i)
        return res
