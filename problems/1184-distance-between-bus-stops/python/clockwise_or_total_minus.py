class Solution:
    def distanceBetweenBusStops(self, distance: List[int], start: int, destination: int) -> int:
        lo, hi = sorted((start, destination))
        between = sum(distance[lo:hi])  # the stretch lo -> hi
        return min(between, sum(distance) - between)  # the two ways round the circle
