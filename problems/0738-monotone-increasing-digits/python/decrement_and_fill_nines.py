class Solution:
    def monotoneIncreasingDigits(self, n: int) -> int:
        d = [int(c) for c in str(n)]
        nines = len(d)  # every position from here on becomes 9
        for i in range(len(d) - 1, 0, -1):
            if d[i - 1] > d[i]:
                d[i - 1] -= 1  # borrow: the left digit goes down by one ...
                nines = i  # ... and everything to its right can be as large as possible
        for i in range(nines, len(d)):
            d[i] = 9
        return int("".join(map(str, d)))
