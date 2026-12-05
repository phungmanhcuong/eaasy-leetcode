class Solution:
    def myAtoi(self, s: str) -> int:
        INT_MAX, INT_MIN = 2**31 - 1, -(2**31)
        n = len(s)
        i = 0
        while i < n and s[i] == " ":  # 1. leading spaces
            i += 1
        negative = False
        if i < n and s[i] in "+-":  # 2. one optional sign
            negative = s[i] == "-"
            i += 1
        res = 0
        while i < n and "0" <= s[i] <= "9":  # 3. digits
            digit = ord(s[i]) - ord("0")
            # 4. would res * 10 + digit pass INT_MAX? then the answer is the limit
            if res > (INT_MAX - digit) // 10:
                return INT_MIN if negative else INT_MAX
            res = res * 10 + digit
            i += 1
        return -res if negative else res
