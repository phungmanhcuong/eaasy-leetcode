class Solution:
    def plusOne(self, digits: List[int]) -> List[int]:
        for i in range(len(digits) - 1, -1, -1):
            if digits[i] < 9:
                digits[i] += 1  # no carry leaves this digit: done
                return digits
            digits[i] = 0  # 9 + 1: write 0 and carry on
        return [1] + digits  # all digits were 9: the result is 1 followed by zeros
