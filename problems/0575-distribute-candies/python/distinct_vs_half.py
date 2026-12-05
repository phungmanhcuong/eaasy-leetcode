class Solution:
    def distributeCandies(self, candyType: List[int]) -> int:
        # she may eat n / 2 candies, and cannot eat more different types than exist
        return min(len(set(candyType)), len(candyType) // 2)
