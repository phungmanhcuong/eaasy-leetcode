class Solution:
    def maxEnergyBoost(self, energyDrinkA: List[int], energyDrinkB: List[int]) -> int:
        a1 = b1 = a2 = b2 = 0  # best totals ending on A / B, for the last hour and the hour before
        for x, y in zip(energyDrinkA, energyDrinkB):
            a = max(a1, b2) + x  # stay on A, or switch from B (skipping an hour)
            b = max(b1, a2) + y
            a2, b2, a1, b1 = a1, b1, a, b
        return max(a1, b1)
