class Solution:
    def countSymmetricIntegers(self, low: int, high: int) -> int:
        count = 0
        for x in range(low, high + 1):
            s = str(x)
            h = len(s) // 2
            if len(s) % 2 == 0 and sum(map(int, s[:h])) == sum(map(int, s[h:])):
                count += 1  # both halves have the same digit sum
        return count
