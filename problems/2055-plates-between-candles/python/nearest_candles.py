class Solution:
    def platesBetweenCandles(self, s: str, queries: List[List[int]]) -> List[int]:
        n = len(s)
        plates = [0] * (n + 1)  # plates[i]: plates among the first i characters
        left_candle, right_candle = [-1] * n, [n] * n  # nearest candle at or before / at or after i
        last = -1
        for i, c in enumerate(s):
            plates[i + 1] = plates[i] + (c == "*")
            if c == "|":
                last = i
            left_candle[i] = last
        nxt = n
        for i in range(n - 1, -1, -1):
            if s[i] == "|":
                nxt = i
            right_candle[i] = nxt
        res = []
        for lo, hi in queries:
            a, b = right_candle[lo], left_candle[hi]  # the first and last candle inside the range
            res.append(plates[b] - plates[a] if a < b else 0)
        return res
