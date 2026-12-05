class Solution:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        @cache
        def can(start: int) -> bool:
            """Can s[start:] be segmented?"""
            if start == len(s):
                return True
            return any(s.startswith(w, start) and can(start + len(w)) for w in wordDict)  # w as the next word

        return can(0)
