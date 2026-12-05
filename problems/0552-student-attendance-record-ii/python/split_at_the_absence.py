class Solution:
    def checkRecord(self, n: int) -> int:
        mod = 1_000_000_007
        # no_a[k]: records of length k over {P, L} without three consecutive L
        no_a = [1, 2, 4] + [0] * max(0, n - 2)
        for k in range(3, n + 1):
            # the record ends with P, PL or PLL, preceded by any valid shorter record
            no_a[k] = (no_a[k - 1] + no_a[k - 2] + no_a[k - 3]) % mod
        total = no_a[n]  # no absence at all
        for i in range(n):  # the single absence is on day i
            total += no_a[i] * no_a[n - 1 - i]
        return total % mod
