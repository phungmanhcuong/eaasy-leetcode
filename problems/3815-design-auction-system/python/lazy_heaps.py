class AuctionSystem:
    def __init__(self):
        self.bid = {}  # (user, item) -> current amount
        self.heaps = defaultdict(list)  # item -> heap of (-amount, -user): highest amount, then highest user

    def addBid(self, userId: int, itemId: int, bidAmount: int) -> None:
        self.bid[(userId, itemId)] = bidAmount
        heapq.heappush(self.heaps[itemId], (-bidAmount, -userId))

    def updateBid(self, userId: int, itemId: int, newAmount: int) -> None:
        self.addBid(userId, itemId, newAmount)  # the old heap entry becomes stale

    def removeBid(self, userId: int, itemId: int) -> None:
        del self.bid[(userId, itemId)]  # its heap entries become stale

    def getHighestBidder(self, itemId: int) -> int:
        h = self.heaps[itemId]
        while h:
            amount, user = -h[0][0], -h[0][1]
            if self.bid.get((user, itemId)) == amount:
                return user  # still up to date
            heapq.heappop(h)  # stale: drop it
        return -1
