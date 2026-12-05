class Solution:
    def checkTwoChessboards(self, coordinate1: str, coordinate2: str) -> bool:
        def colour(c: str) -> int:
            return (ord(c[0]) + ord(c[1])) % 2  # letter + digit: its parity gives the colour

        return colour(coordinate1) == colour(coordinate2)
