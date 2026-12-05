class Solution:
    def totalWaviness(self, num1: int, num2: int) -> int:
        total = 0
        for x in range(num1, num2 + 1):
            s = str(x)
            total += sum(1 for a, b, c in zip(s, s[1:], s[2:]) if (b > a and b > c) or (b < a and b < c))  # peaks, valleys
        return total
