class Solution:
    def nearestPalindromic(self, n: str) -> str:
        length = len(n)
        num = int(n)
        candidates = {
            10 ** (length - 1) - 1,  # 99...9 with one digit fewer (0 when length == 1)
            10 ** length + 1,  # 10...01 with one digit more
        }
        half = int(n[:(length + 1) // 2])  # the left half, middle digit included
        for h in (half - 1, half, half + 1):
            left = str(h)
            # mirror the left half; for an odd length the middle digit is not repeated
            mirror = left[::-1] if length % 2 == 0 else left[-2::-1]
            candidates.add(int(left + mirror))
        candidates.discard(num)  # the number itself is excluded
        return str(min(candidates, key=lambda c: (abs(c - num), c)))  # closest; the smaller one on a tie
