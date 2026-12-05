class Solution:
    def reformat(self, s: str) -> str:
        letters = [c for c in s if c.isalpha()]
        digits = [c for c in s if c.isdigit()]
        if abs(len(letters) - len(digits)) > 1:
            return ""  # the larger group would need two of its own next to each other
        big, small = (letters, digits) if len(letters) >= len(digits) else (digits, letters)
        out = []
        for i, c in enumerate(big):  # big, small, big, small, ...
            out.append(c)
            if i < len(small):
                out.append(small[i])
        return "".join(out)
