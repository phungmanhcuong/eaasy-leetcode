class Solution:
    def maximumWhiteTiles(self, tiles: List[List[int]], carpetLen: int) -> int:
        tiles = sorted(tiles)
        best = covered = j = 0  # covered: tiles of the ranges i..j-1, fully under the carpet
        for i, (start, _) in enumerate(tiles):  # the carpet starts at this range's start
            end = start + carpetLen - 1
            while j < len(tiles) and tiles[j][1] <= end:
                covered += tiles[j][1] - tiles[j][0] + 1
                j += 1
            partial = max(0, end - tiles[j][0] + 1) if j < len(tiles) else 0  # the next range, cut off
            best = max(best, covered + partial)
            if j > i:
                covered -= tiles[i][1] - tiles[i][0] + 1  # range i leaves as the carpet moves on
            else:
                j = i + 1  # range i was only partly covered
        return best
