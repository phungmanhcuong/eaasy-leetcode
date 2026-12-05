class Solution:
    def detectCapitalUse(self, word: str) -> bool:
        capitals = sum(c.isupper() for c in word)
        return (
            capitals == 0  # "leetcode"
            or capitals == len(word)  # "USA"
            or (capitals == 1 and word[0].isupper())  # "Google"
        )
