class Solution:
    def minimumValueSum(self, nums: List[int], andValues: List[int]) -> int:
        m = len(andValues)
        everything = (1 << 20) - 1  # "no number yet": every bit set
        states = {(0, everything): 0}  # (piece number, AND of the open piece) -> cheapest total of closed pieces
        for x in nums:
            nxt = {}
            for (j, a), cost in states.items():
                if j == m:
                    continue  # every piece is closed; no number may be left over
                a &= x  # x joins the open piece
                if a & andValues[j] != andValues[j]:
                    continue  # a bit the target needs is gone for good
                if cost < nxt.get((j, a), inf):
                    nxt[(j, a)] = cost  # keep the piece open
                if a == andValues[j] and cost + x < nxt.get((j + 1, everything), inf):
                    nxt[(j + 1, everything)] = cost + x  # close it here; its value is x
            states = nxt
        return states.get((m, everything), -1)
