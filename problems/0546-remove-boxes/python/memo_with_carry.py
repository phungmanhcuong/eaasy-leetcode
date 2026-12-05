class Solution:
    def removeBoxes(self, boxes: List[int]) -> int:
        @cache
        def best(l: int, r: int, k: int) -> int:
            """Best score for boxes[l..r] when k further boxes of the colour boxes[l] are attached to the left of l
            (they will be removed together with boxes[l])."""
            if l > r:
                return 0
            while l < r and boxes[l + 1] == boxes[l]:  # absorb a run of equal boxes into the carried group
                l += 1
                k += 1
            # option 1: remove the group of k + 1 boxes now
            res = (k + 1) * (k + 1) + best(l + 1, r, 0)
            # option 2: keep the group, first clear everything up to a later box of the same colour, then merge
            for m in range(l + 1, r + 1):
                if boxes[m] == boxes[l]:
                    res = max(res, best(l + 1, m - 1, 0) + best(m, r, k + 1))
            return res

        return best(0, len(boxes) - 1, 0)
