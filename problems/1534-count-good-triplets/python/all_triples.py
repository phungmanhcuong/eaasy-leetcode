class Solution:
    def countGoodTriplets(self, arr: List[int], a: int, b: int, c: int) -> int:
        return sum(
            1
            for x, y, z in combinations(arr, 3)  # every triple in the original order
            if abs(x - y) <= a and abs(y - z) <= b and abs(x - z) <= c
        )
