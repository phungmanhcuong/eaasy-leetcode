class Solution:
    def wateringPlants(self, plants: List[int], capacity: int) -> int:
        steps, water = 0, capacity
        for i, need in enumerate(plants):
            if water < need:
                steps += 2 * i  # from plant i - 1 back to the river and back again
                water = capacity
            steps += 1  # one step forward to plant i
            water -= need
        return steps
