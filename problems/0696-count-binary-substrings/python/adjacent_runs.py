class Solution:
    def countBinarySubstrings(self, s: str) -> int:
        count = 0
        prev, cur = 0, 1  # lengths of the previous run and of the current run
        for i in range(1, len(s)):
            if s[i] == s[i - 1]:
                cur += 1
            else:
                count += min(prev, cur)  # substrings centred on the boundary between the two runs
                prev, cur = cur, 1
        return count + min(prev, cur)  # the last pair of runs
