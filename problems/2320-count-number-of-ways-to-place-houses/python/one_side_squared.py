class Solution:
    def countHousePlacements(self, n: int) -> int:
        mod = 1_000_000_007
        empty, house = 1, 1  # ways for one side whose last plot is empty / has a house
        for _ in range(n - 1):
            empty, house = (empty + house) % mod, empty  # a house only after an empty plot
        side = (empty + house) % mod
        return side * side % mod  # the two sides are independent
