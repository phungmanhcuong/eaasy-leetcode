class Solution:
    def checkRecord(self, n: int) -> int:
        mod = 1_000_000_007
        # p0, l1, l2: no absence so far, ending with 0, 1, 2 late days; q0, m1, m2: the same with one absence
        p0, l1, l2, q0, m1, m2 = 1, 0, 0, 0, 0, 0
        for _ in range(n):
            p0, l1, l2, q0, m1, m2 = (
                (p0 + l1 + l2) % mod,  # 'P' after any state without an absence
                p0,  # 'L' after a run of 0
                l1,  # 'L' after a run of 1
                (p0 + l1 + l2 + q0 + m1 + m2) % mod,  # 'A' after a no-absence state, or 'P' after a one-absence state
                q0,
                m1,
            )
        return (p0 + l1 + l2 + q0 + m1 + m2) % mod
