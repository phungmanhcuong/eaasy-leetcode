class Solution:
    def shoppingOffers(self, price: List[int], special: List[List[int]], needs: List[int]) -> int:
        n = len(price)

        @cache
        def best(remaining: Tuple[int, ...]) -> int:
            """Lowest price for exactly these quantities."""
            cost = sum(q * p for q, p in zip(remaining, price))  # baseline: no offers
            for offer in special:
                # an offer that contains more than is needed cannot be used: extra items are not allowed
                if all(offer[i] <= remaining[i] for i in range(n)):
                    rest = tuple(remaining[i] - offer[i] for i in range(n))
                    cost = min(cost, offer[n] + best(rest))
            return cost

        return best(tuple(needs))
