class Solution:
    def plusOne(self, digits: List[int]) -> List[int]:
        return self.add(digits, 1)

    def add(self, digits: List[int], k: int) -> List[int]:
        """Adds a non-negative integer k to a number given as a digit list (problem 989)."""
        res = []
        carry = k  # the whole k travels as the carry
        i = len(digits) - 1
        while i >= 0 or carry:
            if i >= 0:
                carry += digits[i]
            res.append(carry % 10)
            carry //= 10
            i -= 1
        return res[::-1]
