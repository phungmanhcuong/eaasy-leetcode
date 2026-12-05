class Solution:
    def isValid(self, s: str) -> bool:
        while "abc" in s:
            s = s.replace("abc", "")  # undo every insertion that is currently visible
        return not s
