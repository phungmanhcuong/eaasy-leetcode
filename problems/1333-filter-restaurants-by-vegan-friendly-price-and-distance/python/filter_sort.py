class Solution:
    def filterRestaurants(
        self, restaurants: List[List[int]], veganFriendly: int, maxPrice: int, maxDistance: int
    ) -> List[int]:
        kept = [
            r  # [id, rating, veganFriendly, price, distance]
            for r in restaurants
            if (not veganFriendly or r[2]) and r[3] <= maxPrice and r[4] <= maxDistance
        ]
        kept.sort(key=lambda r: (-r[1], -r[0]))  # best rating first, then larger id
        return [r[0] for r in kept]
