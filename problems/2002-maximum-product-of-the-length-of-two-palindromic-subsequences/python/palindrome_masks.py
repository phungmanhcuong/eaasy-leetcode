class Solution:
    def maxProduct(self, s: str) -> int:
        n = len(s)
        full = (1 << n) - 1
        length = [0] * (1 << n)  # palindrome length for palindromic masks, else 0
        for mask in range(1, full + 1):
            t = "".join(s[i] for i in range(n) if mask >> i & 1)
            if t == t[::-1]:
                length[mask] = len(t)
        best = 0
        for a in range(1, full + 1):
            if length[a]:
                rest = full ^ a  # positions not used by the first palindrome
                b = rest
                while b:
                    best = max(best, length[a] * length[b])
                    b = (b - 1) & rest
        return best
