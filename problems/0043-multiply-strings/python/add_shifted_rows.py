class Solution:
    def multiply(self, num1: str, num2: str) -> str:
        if num1 == "0" or num2 == "0":
            return "0"

        def add(a: str, b: str) -> str:
            """Adds two non-negative decimal strings (problem 415)."""
            res = []
            carry = 0
            i, j = len(a) - 1, len(b) - 1
            while i >= 0 or j >= 0 or carry:
                total = carry + (ord(a[i]) - 48 if i >= 0 else 0) + (ord(b[j]) - 48 if j >= 0 else 0)
                res.append(str(total % 10))
                carry = total // 10
                i -= 1
                j -= 1
            return "".join(reversed(res))

        total = "0"
        for shift, dj in enumerate(reversed(num2)):
            d = ord(dj) - 48
            # one row of the school method: num1 * d, followed by as many zeros as the digit's position
            row = ["0"] * shift
            carry = 0
            for ci in reversed(num1):
                prod = (ord(ci) - 48) * d + carry
                row.append(str(prod % 10))
                carry = prod // 10
            if carry:
                row.append(str(carry))
            total = add(total, "".join(reversed(row)))
        return total
