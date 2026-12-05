class Solution:
    def nthPersonGetsNthSeat(self, n: int) -> float:
        if n == 1:
            return 1.0
        total = 0.0  # f(2) + ... + f(m - 1)
        f = 0.0
        for m in range(2, n + 1):
            # the first passenger takes the own seat (1/m), the last seat (1/m, failure),
            # or the seat of passenger k, which leaves the same problem with m - k + 1 passengers
            f = (1 + total) / m
            total += f
        return f
