class Solution:
    def zigZagArrays(self, n: int, l: int, r: int) -> int:
        mod = 10**9 + 7
        m = r - l + 1
        up = list(range(m))  # length 2 ending at value i after a step up: any smaller first value
        down = [m - 1 - i for i in range(m)]  # after a step down: any bigger first value
        for _ in range(3, n + 1):
            nu = [0] * m
            run = 0
            for i in range(m):
                nu[i] = run  # going up now: the last step went down, from a smaller value
                run = (run + down[i]) % mod
            nd = [0] * m
            run = 0
            for i in range(m - 1, -1, -1):
                nd[i] = run  # going down now: the last step went up, from a bigger value
                run = (run + up[i]) % mod
            up, down = nu, nd
        return (sum(up) + sum(down)) % mod
