class Solution:
    def getHappyString(self, n: int, k: int) -> str:
        block = 1 << (n - 1)  # strings that share the same first letter
        if k > 3 * block:
            return ""
        k -= 1  # count from 0
        out = ["abc"[k // block]]
        k %= block
        for _ in range(n - 1):
            block >>= 1  # strings that share the letters chosen so far plus one more
            options = [c for c in "abc" if c != out[-1]]  # the two letters allowed next, in order
            out.append(options[k // block])
            k %= block
        return "".join(out)
