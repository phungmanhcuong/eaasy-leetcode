class Solution:
    def mirrorFrequency(self, s: str) -> int:
        count = Counter(s)
        total = 0
        for i in range(13):  # a-z, b-y, ..., m-n
            total += abs(count[chr(97 + i)] - count[chr(122 - i)])
        for i in range(5):  # 0-9, 1-8, ..., 4-5
            total += abs(count[str(i)] - count[str(9 - i)])
        return total
