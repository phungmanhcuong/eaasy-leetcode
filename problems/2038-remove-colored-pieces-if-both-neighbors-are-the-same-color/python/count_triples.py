class Solution:
    def winnerOfGame(self, colors: str) -> bool:
        alice = bob = 0
        for a, b, c in zip(colors, colors[1:], colors[2:]):
            if a == b == c:
                if b == "A":
                    alice += 1  # one possible removal for Alice
                else:
                    bob += 1
        return alice > bob  # Alice moves first, so she needs strictly more moves
