class Solution:
    def racecar(self, target: int) -> int:
        dp = [0] * (target + 1)  # dp[t]: shortest sequence that ends at position t with speed +1
        for t in range(1, target + 1):
            k = t.bit_length()  # 2^(k-1) <= t < 2^k
            if t == (1 << k) - 1:
                dp[t] = k  # k accelerations land exactly on t
                continue
            # overshoot: k accelerations to 2^k - 1, reverse, then cover the distance back
            best = k + 1 + dp[(1 << k) - 1 - t]
            # undershoot: k - 1 accelerations, reverse, j accelerations backwards, reverse, then the rest
            for j in range(k - 1):
                reached = (1 << (k - 1)) - 1 - ((1 << j) - 1)
                best = min(best, (k - 1) + 1 + j + 1 + dp[t - reached])
            dp[t] = best
        return dp[target]
