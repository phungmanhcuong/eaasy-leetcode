class Solution:
    def numTilePossibilities(self, tiles: str) -> int:
        found = set()
        for length in range(1, len(tiles) + 1):
            found.update(permutations(tiles, length))  # duplicates collapse in the set
        return len(found)
