class Solution:
    def countAndSay(self, n: int) -> str:
        if n == 1:
            return "1"
        prev = self.countAndSay(n - 1)
        # groupby yields (digit, the run of that digit)
        return "".join(f"{len(list(run))}{digit}" for digit, run in groupby(prev))
