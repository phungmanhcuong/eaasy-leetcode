class Solution:
    def sumAndMultiply(self, s: str, queries: List[List[int]]) -> List[int]:
        mod = 10**9 + 7
        n = len(s)
        val, cnt, total = [0] * (n + 1), [0] * (n + 1), [0] * (n + 1)  # prefix number, digit count, digit sum
        for i, ch in enumerate(s):
            d = int(ch)
            val[i + 1] = val[i] if d == 0 else (val[i] * 10 + d) % mod
            cnt[i + 1] = cnt[i] + (d != 0)
            total[i + 1] = total[i] + d
        res = []
        for l, r in queries:
            r += 1
            x = (val[r] - val[l] * pow(10, cnt[r] - cnt[l], mod)) % mod  # like a rolling hash
            res.append(x * (total[r] - total[l]) % mod)
        return res
