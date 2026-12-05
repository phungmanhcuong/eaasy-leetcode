class Solution:
    def maxIceCream(self, costs: List[int], coins: int) -> int:
        bought = 0
        for price in sorted(costs):
            if price > coins:
                break  # every later bar costs at least as much
            coins -= price
            bought += 1
        return bought
