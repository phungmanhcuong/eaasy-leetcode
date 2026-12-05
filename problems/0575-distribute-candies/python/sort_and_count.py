class Solution:
    def distributeCandies(self, candyType: List[int]) -> int:
        a = sorted(candyType)
        types = 1 + sum(a[i] != a[i - 1] for i in range(1, len(a)))  # a new type begins at every change
        return min(types, len(a) // 2)
