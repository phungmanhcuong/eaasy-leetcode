class Solution:
    def decodeCiphertext(self, encodedText: str, rows: int) -> str:
        cols = len(encodedText) // rows
        out = []
        for start in range(cols):  # one diagonal per column of the top row
            r, c = 0, start
            while r < rows and c < cols:
                out.append(encodedText[r * cols + c])  # cell (r, c) of the grid
                r, c = r + 1, c + 1
        return "".join(out).rstrip(" ")  # the original text has no trailing spaces
