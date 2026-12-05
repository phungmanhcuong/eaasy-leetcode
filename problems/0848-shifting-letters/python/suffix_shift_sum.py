class Solution:
    def shiftingLetters(self, s: str, shifts: List[int]) -> str:
        res = []
        total = 0  # sum of shifts[i:] modulo 26
        for c, shift in zip(reversed(s), reversed(shifts)):
            total = (total + shift) % 26
            res.append(chr(ord("a") + (ord(c) - ord("a") + total) % 26))
        return "".join(reversed(res))
