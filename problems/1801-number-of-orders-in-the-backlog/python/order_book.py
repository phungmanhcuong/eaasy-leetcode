class Solution:
    def getNumberOfBacklogOrders(self, orders: List[List[int]]) -> int:
        buys, sells = [], []  # [-price, amount] (highest price on top), [price, amount] (lowest on top)
        for price, amount, kind in orders:
            if kind == 0:  # buy: trade with the cheapest sell orders at or below our price
                while amount and sells and sells[0][0] <= price:
                    trade = min(amount, sells[0][1])
                    amount -= trade
                    sells[0][1] -= trade
                    if sells[0][1] == 0:
                        heapq.heappop(sells)
                if amount:
                    heapq.heappush(buys, [-price, amount])  # the rest waits in the backlog
            else:  # sell: trade with the highest buy orders at or above our price
                while amount and buys and -buys[0][0] >= price:
                    trade = min(amount, buys[0][1])
                    amount -= trade
                    buys[0][1] -= trade
                    if buys[0][1] == 0:
                        heapq.heappop(buys)
                if amount:
                    heapq.heappush(sells, [price, amount])
        return (sum(a for _, a in buys) + sum(a for _, a in sells)) % 1_000_000_007
