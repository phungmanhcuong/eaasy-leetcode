class Solution:
    def orderOfLargestPlusSign(self, n: int, mines: List[List[int]]) -> int:
        mined = {(r, c) for r, c in mines}
        best = 0
        for r in range(n):
            for c in range(n):
                order = 0
                # order k needs the four cells at distance k - 1 from the centre
                while (r - order >= 0 and r + order < n and c - order >= 0 and c + order < n
                       and (r - order, c) not in mined and (r + order, c) not in mined
                       and (r, c - order) not in mined and (r, c + order) not in mined):
                    order += 1
                best = max(best, order)
        return best
