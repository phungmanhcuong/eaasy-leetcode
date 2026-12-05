class Solution:
    def reorderSpaces(self, text: str) -> str:
        spaces = text.count(" ")
        words = text.split()
        gaps = len(words) - 1
        between = spaces // gaps if gaps else 0  # as many as possible, the same in every gap
        return (" " * between).join(words) + " " * (spaces - between * gaps)  # what is left goes at the end
