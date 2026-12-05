class Solution:
    def isPalindrome(self, x: int) -> bool:
        # a minus sign has no partner; a last digit 0 would need a first digit 0, true only for 0 itself
        if x < 0 or (x % 10 == 0 and x != 0):
            return False
        half = 0  # the lower digits of x, reversed
        while x > half:
            half = half * 10 + x % 10
            x //= 10
        # even number of digits: both halves are equal; odd: drop the middle digit from `half`
        return x == half or x == half // 10
