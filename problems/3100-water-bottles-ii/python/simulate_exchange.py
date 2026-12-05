class Solution:
    def maxBottlesDrunk(self, numBottles: int, numExchange: int) -> int:
        drunk = empty = numBottles
        while empty >= numExchange:
            empty -= numExchange  # trade
            numExchange += 1  # the next trade costs one more
            drunk += 1  # drink the new bottle
            empty += 1
        return drunk
