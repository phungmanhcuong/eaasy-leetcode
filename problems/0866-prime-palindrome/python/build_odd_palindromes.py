class Solution:
    def primePalindrome(self, n: int) -> int:
        def is_prime(x: int) -> bool:
            if x < 2:
                return False
            d = 2
            while d * d <= x:
                if x % d == 0:
                    return False
                d += 1
            return True

        if n <= 11:
            return next(x for x in (2, 3, 5, 7, 11) if x >= n)  # 11: the only prime palindrome of even length
        half = 10
        while True:
            # odd-length palindromes in increasing order: the left half (with the middle digit) counts up
            left = str(half)
            pal = int(left + left[-2::-1])  # mirror everything except the middle digit
            if pal >= n and is_prime(pal):
                return pal
            half += 1
