class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        joined = ""
        for w in words:
            joined += w
            if len(joined) >= len(s):
                return joined == s  # must end exactly at a word boundary
        return False  # all words together are still too short
