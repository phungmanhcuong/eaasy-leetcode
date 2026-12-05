class Solution:
    def printVertically(self, s: str) -> List[str]:
        words = s.split()
        # pad short words with spaces, read column by column, and drop trailing spaces
        return ["".join(col).rstrip() for col in zip_longest(*words, fillvalue=" ")]
