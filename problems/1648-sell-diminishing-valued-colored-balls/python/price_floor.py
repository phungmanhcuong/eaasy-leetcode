class Solution:
    def maxProfit(self, inventory: List[int], orders: int) -> int:
        lo, hi = 0, max(inventory)  # the highest price T with at least `orders` balls priced >= T
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if sum(max(0, x - mid + 1) for x in inventory) >= orders:
                lo = mid
            else:
                hi = mid - 1
        price = lo  # we sell down to this price (partly)
        total = sold = 0
        for x in inventory:
            if x > price:  # sell this colour from x down to price + 1
                total += (x + price + 1) * (x - price) // 2
                sold += x - price
        total += (orders - sold) * price  # the rest at exactly `price`
        return total % 1_000_000_007
