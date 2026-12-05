class Solution:
    def getSmallestString(self, s: str, k: int) -> str:
        a = list(s)
        for i, ch in enumerate(a):
            if k == 0:
                break
            c = ord(ch) - 97
            to_a = min(c, 26 - c)  # steps to 'a', going down or wrapping up past 'z'
            if to_a <= k:
                a[i] = "a"
                k -= to_a
            else:
                a[i] = chr(ord(ch) - k)  # as low as the budget allows
                k = 0
        return "".join(a)
