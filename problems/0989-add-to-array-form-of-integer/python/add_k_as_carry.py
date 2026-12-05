class Solution:
    def addToArrayForm(self, num: List[int], k: int) -> List[int]:
        res = []
        carry = k  # everything not yet added, k included
        i = len(num) - 1
        while i >= 0 or carry:
            if i >= 0:
                carry += num[i]
                i -= 1
            carry, digit = divmod(carry, 10)
            res.append(digit)
        return res[::-1]
