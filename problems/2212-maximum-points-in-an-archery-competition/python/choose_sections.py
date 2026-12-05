class Solution:
    def maximumBobPoints(self, numArrows: int, aliceArrows: List[int]) -> List[int]:
        best_score, best_mask = -1, 0
        for mask in range(1 << 12):  # the sections Bob wins
            arrows = sum(aliceArrows[k] + 1 for k in range(12) if mask >> k & 1)  # one more than Alice
            score = sum(k for k in range(12) if mask >> k & 1)
            if arrows <= numArrows and score > best_score:
                best_score, best_mask = score, mask
        bob = [aliceArrows[k] + 1 if best_mask >> k & 1 else 0 for k in range(12)]
        bob[0] += numArrows - sum(bob)  # the leftover arrows must go somewhere
        return bob
