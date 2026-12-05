class Solution:
    def modifyString(self, s: str) -> str:
        a = list(s)
        for i, ch in enumerate(a):
            if ch == "?":
                left = a[i - 1] if i else ""
                right = a[i + 1] if i + 1 < len(a) else ""
                a[i] = next(c for c in "abc" if c != left and c != right)  # two neighbours block at most two
        return "".join(a)
