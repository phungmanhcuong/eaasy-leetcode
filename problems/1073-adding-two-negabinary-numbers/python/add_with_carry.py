class Solution:
    def addNegabinary(self, arr1: List[int], arr2: List[int]) -> List[int]:
        digits = []  # least significant first
        i, j = len(arr1) - 1, len(arr2) - 1
        carry = 0
        while i >= 0 or j >= 0 or carry:
            total = carry
            if i >= 0:
                total += arr1[i]
                i -= 1
            if j >= 0:
                total += arr2[j]
                j -= 1
            digits.append(total & 1)  # the digit is the parity (works for -1 as well)
            carry = -(total >> 1)  # two units here are worth minus one unit of the next position
        while len(digits) > 1 and digits[-1] == 0:
            digits.pop()  # no leading zeros
        return digits[::-1]
