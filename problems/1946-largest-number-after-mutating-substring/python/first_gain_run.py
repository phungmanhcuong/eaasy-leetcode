class Solution:
    def maximumNumber(self, num: str, change: List[int]) -> str:
        d = list(num)
        i = 0
        while i < len(d) and change[int(d[i])] <= int(d[i]):
            i += 1  # no gain yet: leave these digits alone
        while i < len(d) and change[int(d[i])] >= int(d[i]):
            d[i] = str(change[int(d[i])])  # gain or no loss: keep the run going
            i += 1
        return "".join(d)
