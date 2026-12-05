class Solution:
    def largestPalindrome(self, n: int) -> int:
        if n == 1:
            return 9  # 9 = 3 x 3 is the largest one-digit product that is a palindrome
        power = 10 ** n
        # factors (power - x) and (power - y): product = power * (power - (x + y)) + x * y
        for a in range(2, power):  # a = x + y; a small sum means a large palindrome
            upper = power - a  # the left half of the palindrome
            lower = int(str(upper)[::-1])  # the right half must be its mirror image, and equal x * y
            disc = a * a - 4 * lower  # x and y are the roots of t^2 - a t + lower = 0
            if disc >= 0 and isqrt(disc) ** 2 == disc:  # integer roots: the factors exist
                return (upper * power + lower) % 1337
        return -1
