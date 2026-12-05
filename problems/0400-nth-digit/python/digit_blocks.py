class Solution:
    def findNthDigit(self, n: int) -> int:
        length = 1  # digits per number in the current block
        count = 9  # how many numbers the block has: 9, 90, 900, ...
        first = 1  # first number of the block: 1, 10, 100, ...
        while n > length * count:
            n -= length * count  # skip the whole block
            length += 1
            count *= 10
            first *= 10
        number = first + (n - 1) // length  # the number that contains the digit
        return int(str(number)[(n - 1) % length])  # the digit inside it, counted from the left
