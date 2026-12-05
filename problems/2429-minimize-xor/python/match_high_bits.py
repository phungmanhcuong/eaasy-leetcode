class Solution:
    def minimizeXor(self, num1: int, num2: int) -> int:
        left = bin(num2).count("1")  # 1-bits x must have
        x = 0
        for b in range(30, -1, -1):
            if left and num1 >> b & 1:
                x |= 1 << b  # cancel num1's biggest bits first
                left -= 1
        for b in range(31):
            if left and not x >> b & 1:
                x |= 1 << b  # the rest go where they add the least
                left -= 1
        return x
