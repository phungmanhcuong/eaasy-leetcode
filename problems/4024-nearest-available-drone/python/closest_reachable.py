class Solution:
    def nearestDrone(self, drones: List[List[int]], target: List[int]) -> int:
        best, best_dist = -1, inf
        for i, (x, y, rng) in enumerate(drones):
            d = abs(x - target[0]) + abs(y - target[1])
            if d <= rng and d < best_dist:  # reachable, and strictly closer
                best, best_dist = i, d
        return best
