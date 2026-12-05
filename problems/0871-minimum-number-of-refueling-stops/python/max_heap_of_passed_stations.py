class Solution:
    def minRefuelStops(self, target: int, startFuel: int, stations: List[List[int]]) -> int:
        passed = []  # fuel of the stations driven past, as a max-heap (negated)
        reach = startFuel  # farthest position reachable with the fuel taken so far
        stops = i = 0
        while reach < target:
            while i < len(stations) and stations[i][0] <= reach:
                heappush(passed, -stations[i][1])  # within reach: an option, not yet a stop
                i += 1
            if not passed:
                return -1  # stuck: nothing left to take
            reach -= heappop(passed)  # one more stop, at the station that gives the most
            stops += 1
        return stops
