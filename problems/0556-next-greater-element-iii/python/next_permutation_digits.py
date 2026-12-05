class Solution:
    def nextGreaterElement(self, n: int) -> int:
        d = list(str(n))
        i = len(d) - 2
        while i >= 0 and d[i] >= d[i + 1]:
            i -= 1  # the suffix behind i is non-increasing: already the largest arrangement of its digits
        if i < 0:
            return -1  # all digits non-increasing: no larger arrangement exists
        j = len(d) - 1
        while d[j] <= d[i]:
            j -= 1  # the smallest digit of the suffix that is larger than d[i]
        d[i], d[j] = d[j], d[i]
        d[i + 1:] = reversed(d[i + 1:])  # make the suffix as small as possible
        value = int("".join(d))
        return value if value <= 2**31 - 1 else -1
