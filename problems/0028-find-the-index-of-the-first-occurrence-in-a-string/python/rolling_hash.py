class Solution:
    def strStr(self, haystack: str, needle: str) -> int:
        MOD, BASE = 1_000_000_007, 131
        n, m = len(haystack), len(needle)
        if m > n:
            return -1
        high = pow(BASE, m - 1, MOD)  # the weight of the character that leaves the window
        want = have = 0
        for i in range(m):
            want = (want * BASE + ord(needle[i])) % MOD
            have = (have * BASE + ord(haystack[i])) % MOD
        for start in range(n - m + 1):
            # equal hashes can be a coincidence: confirm with a real comparison
            if have == want and haystack.startswith(needle, start):
                return start
            if start + m < n:
                have = (have - ord(haystack[start]) * high) % MOD  # drop the left character
                have = (have * BASE + ord(haystack[start + m])) % MOD  # add the right character
        return -1
