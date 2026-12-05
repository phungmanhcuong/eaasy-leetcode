class Solution:
    def getSmallestString(self, n: int, k: int) -> str:
        s = ["a"] * n  # every letter is worth at least 1
        extra = k - n  # value still to add
        for i in range(n - 1, -1, -1):  # the back letters can be big without hurting the order
            if extra == 0:
                break
            add = min(25, extra)
            s[i] = chr(ord("a") + add)
            extra -= add
        return "".join(s)
