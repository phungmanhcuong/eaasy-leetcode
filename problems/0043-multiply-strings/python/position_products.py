class Solution:
    def multiply(self, num1: str, num2: str) -> str:
        if num1 == "0" or num2 == "0":
            return "0"
        m, n = len(num1), len(num2)
        digits = [0] * (m + n)  # the product has at most m + n digits; index 0 is the highest
        for i in range(m - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                # digit i times digit j lands on positions i + j (tens) and i + j + 1 (ones)
                total = (ord(num1[i]) - 48) * (ord(num2[j]) - 48) + digits[i + j + 1]
                digits[i + j + 1] = total % 10
                digits[i + j] += total // 10
        res = "".join(map(str, digits)).lstrip("0")
        return res or "0"
