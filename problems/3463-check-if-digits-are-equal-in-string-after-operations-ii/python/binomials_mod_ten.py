class Solution:
    def hasSameDigits(self, s: str) -> bool:
        small = [[comb(a, b) % 5 for b in range(5)] for a in range(5)]  # C(a, b) mod 5 for a, b < 5

        def binom_mod10(n: int, k: int) -> int:
            mod2 = 1 if k & n == k else 0  # Lucas mod 2: every bit of k is also in n
            mod5 = 1
            while n or k:  # Lucas mod 5: multiply digit by digit in base 5
                a, b = n % 5, k % 5
                if b > a:
                    mod5 = 0
                    break
                mod5 = mod5 * small[a][b] % 5
                n, k = n // 5, k // 5
            return mod5 if mod5 % 2 == mod2 else mod5 + 5  # the number 0..9 with these two remainders

        top = len(s) - 2  # rounds until two digits are left
        d = [int(c) for c in s]
        first = second = 0
        for i in range(top + 1):
            c = binom_mod10(top, i)
            first = (first + c * d[i]) % 10
            second = (second + c * d[i + 1]) % 10
        return first == second
