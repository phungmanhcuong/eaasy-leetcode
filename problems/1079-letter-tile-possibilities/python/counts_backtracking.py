class Solution:
    def numTilePossibilities(self, tiles: str) -> int:
        count = Counter(tiles)

        def extend() -> int:
            """Number of non-empty sequences that can be appended using the remaining tiles."""
            total = 0
            for letter in count:
                if count[letter] == 0:
                    continue
                count[letter] -= 1  # use one tile of this letter as the next character
                total += 1 + extend()  # the sequence that ends here, plus all longer ones
                count[letter] += 1
            return total

        return extend()
