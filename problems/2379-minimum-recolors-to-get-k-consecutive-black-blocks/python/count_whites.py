class Solution:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        white = blocks[:k].count("W")
        best = white
        for i in range(k, len(blocks)):
            white += (blocks[i] == "W") - (blocks[i - k] == "W")  # one block in, one block out
            best = min(best, white)  # each white block in the window must be repainted
        return best
