class Solution:
    def countDigitOne(self, n: int) -> int:
        count = 0
        place = 1  # 1, 10, 100, ...
        while place <= n:
            higher = n // (place * 10)  # the digits to the left of this place
            digit = n // place % 10  # the digit at this place
            lower = n % place  # the digits to the right
            if digit == 0:
                count += higher * place  # only complete blocks
            elif digit == 1:
                count += higher * place + lower + 1  # complete blocks, plus the started one
            else:
                count += (higher + 1) * place  # the current block is complete too
            place *= 10
        return count
