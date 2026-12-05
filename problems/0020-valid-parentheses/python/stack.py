class Solution:
    def isValid(self, s: str) -> bool:
        if len(s) % 2:
            return False  # pairs need an even length
        closer = {"(": ")", "[": "]", "{": "}"}
        expected = []  # closers still owed, innermost on top
        for c in s:
            if c in closer:
                expected.append(closer[c])
            elif not expected or expected.pop() != c:
                return False
        return not expected
