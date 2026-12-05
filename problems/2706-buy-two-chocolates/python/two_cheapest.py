class Solution:
    def buyChoco(self, prices: List[int], money: int) -> int:
        a, b = sorted(prices)[:2]  # the two cheapest
        return money - (a + b) if a + b <= money else money  # too expensive: keep all the money
