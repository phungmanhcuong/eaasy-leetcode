class Solution:
    def maximumPoints(self, enemyEnergies: List[int], currentEnergy: int) -> int:
        low = min(enemyEnergies)
        if currentEnergy < low:
            return 0  # cannot even get the first point
        # absorb every enemy except the weakest one, then keep beating the weakest one
        return (currentEnergy + sum(enemyEnergies) - low) // low
