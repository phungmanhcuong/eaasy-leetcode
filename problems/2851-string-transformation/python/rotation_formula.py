class Solution:
    def numberOfWays(self, s: str, t: str, k: int) -> int:
        mod = 1_000_000_007
        n = len(s)
        fail = [0] * n  # KMP failure function of t
        j = 0
        for i in range(1, n):
            while j and t[i] != t[j]:
                j = fail[j - 1]
            if t[i] == t[j]:
                j += 1
            fail[i] = j
        zero_good, other_good = False, 0  # good rotations by 0, and by 1..n-1
        j = 0
        for i, c in enumerate(s + s[:-1]):  # each place t starts in s + s is one good rotation
            while j and c != t[j]:
                j = fail[j - 1]
            if c == t[j]:
                j += 1
            if j == n:
                if i - n + 1 == 0:
                    zero_good = True
                else:
                    other_good += 1
                j = fail[j - 1]
        sign = 1 if k % 2 == 0 else mod - 1  # (-1)^k
        total = pow(n - 1, k, mod)  # (n - 1)^k sequences in total
        inv = pow(n, mod - 2, mod)  # dividing by n
        to_zero = (total + (n - 1) * sign) * inv % mod  # sequences ending at rotation 0
        to_other = (total - sign) * inv % mod  # sequences ending at any one other rotation
        return ((to_zero if zero_good else 0) + other_good * to_other) % mod
