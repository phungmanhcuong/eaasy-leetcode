class Solution:
    def largestPalindrome(self, n: int, k: int) -> str:
        m = (n + 1) // 2  # digits we choose (the rest are mirrored)
        pow10 = [1 % k]
        for _ in range(n - 1):
            pow10.append(pow10[-1] * 10 % k)
        weight = [pow10[i] if i == n - 1 - i else (pow10[i] + pow10[n - 1 - i]) % k for i in range(m)]
        can = [set() for _ in range(m + 1)]  # can[i]: remainders that digits i..m-1 can add up to
        can[m] = {0}
        for i in range(m - 1, -1, -1):
            can[i] = {(r + d * weight[i]) % k for r in can[i + 1] for d in range(10)}
        res = [""] * n
        total = 0  # remainder of the digits chosen so far
        for i in range(m):
            for d in range(9, -1, -1):  # the biggest digit that still allows a total of 0
                after = (total + d * weight[i]) % k
                if (-after) % k in can[i + 1]:
                    res[i] = res[n - 1 - i] = str(d)
                    total = after
                    break
        return "".join(res)
