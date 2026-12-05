class Solution:
    def corpFlightBookings(self, bookings: List[List[int]], n: int) -> List[int]:
        change = [0] * (n + 1)  # change[i]: seats added when going from flight i to flight i + 1 (0-indexed)
        for first, last, seats in bookings:
            change[first - 1] += seats  # from flight `first` on
            change[last] -= seats  # no longer after flight `last`
        return list(accumulate(change[:n]))
