class Solution:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        mod = 1_000_000_007
        end0 = [[0] * (one + 1) for _ in range(zero + 1)]  # i zeros, j ones, last is 0
        end1 = [[0] * (one + 1) for _ in range(zero + 1)]  # ... last is 1
        for i in range(1, min(zero, limit) + 1):
            end0[i][0] = 1  # only zeros
        for j in range(1, min(one, limit) + 1):
            end1[0][j] = 1  # only ones
        for i in range(1, zero + 1):
            for j in range(1, one + 1):
                # add a 0 to anything; drop the arrays where that makes limit + 1 zeros in a row
                end0[i][j] = (end0[i - 1][j] + end1[i - 1][j] - (end1[i - limit - 1][j] if i > limit else 0)) % mod
                end1[i][j] = (end1[i][j - 1] + end0[i][j - 1] - (end0[i][j - limit - 1] if j > limit else 0)) % mod
        return (end0[zero][one] + end1[zero][one]) % mod
