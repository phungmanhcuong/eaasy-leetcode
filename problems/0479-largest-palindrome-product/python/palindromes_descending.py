class Solution:
    def largestPalindrome(self, n: int) -> int:
        if n == 1:
            return 9
        top = 10 ** n - 1  # the largest n-digit number
        low = 10 ** (n - 1)  # the smallest
        for left in range(top, low - 1, -1):
            pal = int(str(left) + str(left)[::-1])  # append the mirror image of the left half
            x = top
            while x * x >= pal:  # the larger factor is at least sqrt(pal)
                if pal % x == 0 and pal // x >= low:
                    return pal % 1337
                x -= 1
        return -1
