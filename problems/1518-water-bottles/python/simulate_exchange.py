class Solution:
    def numWaterBottles(self, numBottles: int, numExchange: int) -> int:
        drunk = empty = numBottles
        while empty >= numExchange:
            fresh = empty // numExchange  # trade empties for full bottles
            drunk += fresh
            empty = empty % numExchange + fresh  # leftover empties plus the ones just drunk
        return drunk
