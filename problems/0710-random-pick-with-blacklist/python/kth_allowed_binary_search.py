class Solution:
    def __init__(self, n: int, blacklist: List[int]):
        self.black = sorted(blacklist)
        self.allowed = n - len(blacklist)

    def pick(self) -> int:
        r = random.randrange(self.allowed)  # the rank of the answer among the allowed numbers
        # black[i] - i = number of allowed values below black[i]; count the blacklisted values before rank r
        lo, hi = 0, len(self.black)
        while lo < hi:
            mid = (lo + hi) // 2
            if self.black[mid] - mid <= r:
                lo = mid + 1  # black[mid] lies before the r-th allowed number
            else:
                hi = mid
        return r + lo  # skip the lo blacklisted numbers that come first
