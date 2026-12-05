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

        x = n
        while True:
            if 10_000_000 < x < 100_000_000:
                x = 100_000_000  # every eight-digit palindrome is divisible by 11
            text = str(x)
            if text == text[::-1] and is_prime(x):  # the cheap test first
                return x
            x += 1
