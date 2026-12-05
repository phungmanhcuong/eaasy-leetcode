class Solution:
    def smallestBeautifulString(self, s: str, k: int) -> str:
        a = list(s)
        n = len(a)
        letters = [chr(97 + i) for i in range(k)]

        def fits(i: int, c: str) -> bool:
            """No palindrome of length 2 or 3: c must differ from the two letters before it."""
            return (i < 1 or a[i - 1] != c) and (i < 2 or a[i - 2] != c)

        for i in range(n - 1, -1, -1):
            for c in letters:
                if c > a[i] and fits(i, c):  # the smallest letter that raises position i
                    a[i] = c
                    for j in range(i + 1, n):  # then the smallest valid letters after it
                        a[j] = next(d for d in letters if fits(j, d))
                    return "".join(a)
        return ""
