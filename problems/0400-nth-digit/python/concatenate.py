class Solution:
    def findNthDigit(self, n: int) -> int:
        number = 1
        while True:
            text = str(number)
            if n <= len(text):
                return int(text[n - 1])
            n -= len(text)  # this number is used up
            number += 1
