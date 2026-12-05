class Solution:
    def countAsterisks(self, s: str) -> int:
        return sum(part.count("*") for part in s.split("|")[::2])  # even pieces are outside the bar pairs
