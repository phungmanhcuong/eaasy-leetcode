class Solution:
    def generateTag(self, caption: str) -> str:
        words = caption.split()
        camel = "".join(w.lower() if i == 0 else w.capitalize() for i, w in enumerate(words))  # first word lowercase
        letters = "".join(c for c in camel if c.isalpha())  # only letters stay
        return ("#" + letters)[:100]
