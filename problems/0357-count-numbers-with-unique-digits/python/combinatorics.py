class Solution:
    def countNumbersWithUniqueDigits(self, n: int) -> int:
        total = 1  # the number 0
        with_length = 9  # numbers with exactly 1 digit and no leading zero: 1..9
        choices = 9  # choices for the next digit: 10 digits minus those already used
        for _ in range(min(n, 10)):
            total += with_length
            with_length *= choices  # append one more digit that differs from all before it
            choices -= 1
        return total
