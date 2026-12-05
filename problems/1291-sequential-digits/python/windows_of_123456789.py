class Solution:
    def sequentialDigits(self, low: int, high: int) -> List[int]:
        digits = "123456789"
        res = []
        for length in range(2, 10):  # shorter numbers first, so the list comes out sorted
            for start in range(10 - length):
                value = int(digits[start : start + length])
                if low <= value <= high:
                    res.append(value)
        return res
