class Solution:
    def getLucky(self, s: str, k: int) -> int:
        digits = "".join(str(ord(c) - 96) for c in s)  # each letter becomes its position 1..26
        for _ in range(k):
            digits = str(sum(map(int, digits)))  # one transform: add the digits
        return int(digits)
