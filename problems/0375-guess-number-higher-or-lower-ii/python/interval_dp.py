class Solution:
    def getMoneyAmount(self, n: int) -> int:
        # cost[lo][hi]: money that guarantees a win when the number is known to be in lo..hi
        cost = [[0] * (n + 2) for _ in range(n + 2)]
        for length in range(2, n + 1):
            for lo in range(1, n - length + 2):
                hi = lo + length - 1
                row = cost[lo]
                best = inf
                # a first guess in the lower half is never better: start at the middle
                for guess in range((lo + hi) // 2, hi + 1):
                    # pay the guess, then the adversary sends us to the more expensive side
                    left, right = row[guess - 1], cost[guess + 1][hi]
                    worst = guess + (left if left > right else right)
                    if worst < best:
                        best = worst
                row[hi] = best
        return cost[1][n]
