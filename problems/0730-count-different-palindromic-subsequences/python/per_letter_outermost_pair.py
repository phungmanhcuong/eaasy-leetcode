class Solution:
    def countPalindromicSubsequences(self, s: str) -> int:
        mod = 1_000_000_007
        n = len(s)
        letters = sorted(set(s))
        # next_at[i][c]: first index >= i holding letter c (n if none); prev_at[i][c]: last index <= i (-1)
        next_at = [None] * n + [{c: n for c in letters}]
        for i in range(n - 1, -1, -1):
            next_at[i] = dict(next_at[i + 1])
            next_at[i][s[i]] = i
        prev_at = [None] * n
        cur = {c: -1 for c in letters}
        for i in range(n):
            cur = dict(cur)
            cur[s[i]] = i
            prev_at[i] = cur

        @cache
        def count(i: int, j: int) -> int:
            """Distinct non-empty palindromic subsequences of s[i..j]."""
            if i > j:
                return 0
            total = 0
            for c in letters:  # palindromes that start and end with letter c
                lo, hi = next_at[i][c], prev_at[j][c]
                if lo > j or hi < i:
                    continue  # the letter does not occur
                total += 1  # "c"
                if lo < hi:
                    total += 1 + count(lo + 1, hi - 1)  # "cc" and "c X c": the outermost pair loses nothing
            return total % mod

        return count(0, n - 1)
