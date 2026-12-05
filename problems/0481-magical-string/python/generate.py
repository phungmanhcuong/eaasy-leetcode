class Solution:
    def magicalString(self, n: int) -> int:
        s = [1, 2, 2]
        read = 2  # s[read] is the length of the next group to write
        digit = 1  # groups alternate between 1 and 2; "1", "22" are written, so the next is 1
        while len(s) < n:
            s.extend([digit] * s[read])
            digit = 3 - digit  # switch between 1 and 2
            read += 1
        return s[:n].count(1)
