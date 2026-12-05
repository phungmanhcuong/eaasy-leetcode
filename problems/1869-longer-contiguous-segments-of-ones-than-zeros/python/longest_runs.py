class Solution:
    def checkZeroOnes(self, s: str) -> bool:
        longest = {"0": 0, "1": 0}
        for digit, group in groupby(s):
            longest[digit] = max(longest[digit], len(list(group)))
        return longest["1"] > longest["0"]
