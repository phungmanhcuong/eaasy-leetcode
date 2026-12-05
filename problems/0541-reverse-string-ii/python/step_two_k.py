class Solution:
    def reverseStr(self, s: str, k: int) -> str:
        a = list(s)
        for start in range(0, len(a), 2 * k):
            a[start:start + k] = reversed(a[start:start + k])  # a slice past the end simply stops at the end
        return "".join(a)
