class Solution:
    def addBinary(self, a: str, b: str) -> str:
        x, y = int(a, 2), int(b, 2)
        while y:
            # XOR adds every column, ignoring carries; AND finds the carries, shifted to their column
            x, y = x ^ y, (x & y) << 1
        return bin(x)[2:]
