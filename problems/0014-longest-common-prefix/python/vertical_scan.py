class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        first = strs[0]
        for col, c in enumerate(first):
            for s in strs:
                if col == len(s) or s[col] != c:
                    return first[:col]  # this column breaks the prefix
        return first
