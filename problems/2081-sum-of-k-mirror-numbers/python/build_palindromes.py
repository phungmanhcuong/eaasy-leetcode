class Solution:
    def kMirror(self, k: int, n: int) -> int:
        def in_base(x: int) -> list:
            digits = []
            while x:
                digits.append(x % k)
                x //= k
            return digits

        total = found = 0
        length = 1
        while True:
            half = (length + 1) // 2  # the first half decides the whole palindrome
            for first in range(10 ** (half - 1), 10**half):
                s = str(first)
                p = int(s + (s[-2::-1] if length % 2 else s[::-1]))  # mirror, sharing the middle digit if odd
                d = in_base(p)
                if d == d[::-1]:
                    total += p
                    found += 1
                    if found == n:
                        return total
            length += 1
