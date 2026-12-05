class Solution:
    def numberOfLines(self, widths: List[int], s: str) -> List[int]:
        lines, width = 1, 0  # width: pixels used on the current line
        for c in s:
            w = widths[ord(c) - ord("a")]
            if width + w > 100:
                lines += 1  # the letter does not fit: it starts the next line
                width = w
            else:
                width += w
        return [lines, width]
