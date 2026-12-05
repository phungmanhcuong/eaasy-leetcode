class Solution:
    def validUtf8(self, data: List[int]) -> bool:
        pending = 0  # continuation bytes still expected for the current character
        for value in data:
            b = value & 0xFF  # only the lowest 8 bits are data
            if pending:
                if b >> 6 != 0b10:
                    return False  # a continuation byte must look like 10xxxxxx
                pending -= 1
            elif b >> 7 == 0:
                pending = 0  # 0xxxxxxx: a 1-byte character
            elif b >> 5 == 0b110:
                pending = 1  # 110xxxxx: one more byte follows
            elif b >> 4 == 0b1110:
                pending = 2
            elif b >> 3 == 0b11110:
                pending = 3
            else:
                return False  # 10xxxxxx as a first byte, or 11111xxx
        return pending == 0  # the last character must be complete
