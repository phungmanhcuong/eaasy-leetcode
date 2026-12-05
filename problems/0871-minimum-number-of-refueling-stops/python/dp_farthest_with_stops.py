class Solution:
    def minRefuelStops(self, target: int, startFuel: int, stations: List[List[int]]) -> int:
        n = len(stations)
        far = [startFuel] + [0] * n  # far[j]: farthest position reachable using exactly j stops
        for i, (pos, fuel) in enumerate(stations):
            for j in range(i, -1, -1):  # downwards: a station is used at most once
                if far[j] >= pos:  # this station can be reached with j earlier stops
                    far[j + 1] = max(far[j + 1], far[j] + fuel)
        return next((j for j, reach in enumerate(far) if reach >= target), -1)
