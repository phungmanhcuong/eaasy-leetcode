class Solution:
    def maximumEvenSplit(self, finalSum: int) -> List[int]:
        if finalSum % 2:
            return []  # even numbers can only add up to an even sum
        res, nxt, left = [], 2, finalSum
        while left >= nxt:
            res.append(nxt)  # the smallest even number not used yet
            left -= nxt
            nxt += 2
        res[-1] += left  # the leftover (smaller than nxt) joins the largest number
        return res
