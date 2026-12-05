class Solution:
    def rotatedDigits(self, n: int) -> int:
        count = 0
        for x in range(1, n + 1):
            digits = set(str(x))
            # no digit without a rotated form, and at least one digit that changes
            if not digits & set("347") and digits & set("2569"):
                count += 1
        return count
