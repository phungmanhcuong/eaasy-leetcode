class Solution:
    def numberOfSpecialChars(self, word: str) -> int:
        last_lower, first_upper = {}, {}
        for i, c in enumerate(word):
            if c.islower():
                last_lower[c] = i
            else:
                first_upper.setdefault(c.lower(), i)
        # every lowercase copy comes before every uppercase copy
        return sum(1 for c in last_lower if c in first_upper and last_lower[c] < first_upper[c])
