class Solution:
    def smallestPalindrome(self, s: str, k: int) -> str:
        n = len(s)
        cap = k + 1  # counts above this are all "too many"
        count = [0] * 26
        for c in s[:n // 2]:
            count[ord(c) - 97] += 1  # the first half holds the half letters

        def choose(a: int, r: int) -> int:
            r = min(r, a - r)
            v = 1
            for i in range(r):
                v = v * (a - i) // (i + 1)  # exact; the values only grow while i < r
                if v >= cap:
                    return cap
            return v

        def arrangements() -> int:
            """Different orders of the remaining letters (a multinomial), capped."""
            total, placed = 1, 0
            for c in count:
                placed += c
                total = min(cap, total * choose(placed, c))  # choose spots for this letter
                if total == cap:
                    return cap
            return total

        if arrangements() < k:
            return ""  # fewer than k palindromes
        half = []
        for _ in range(n // 2):
            for c in range(26):
                if not count[c]:
                    continue
                count[c] -= 1
                ways = arrangements()  # halves that continue with letter c
                if k > ways:
                    k -= ways  # skip them all
                    count[c] += 1
                else:
                    half.append(chr(97 + c))
                    break
        h = "".join(half)
        return h + (s[n // 2] if n % 2 else "") + h[::-1]
