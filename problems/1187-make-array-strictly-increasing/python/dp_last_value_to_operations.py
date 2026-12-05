class Solution:
    def makeArrayIncreasing(self, arr1: List[int], arr2: List[int]) -> int:
        candidates = sorted(set(arr2))
        best = {-1: 0}  # last value of the prefix -> fewest operations; -1: nothing placed yet
        for x in arr1:
            nxt = {}
            for last, ops in best.items():
                if x > last:
                    nxt[x] = min(nxt.get(x, inf), ops)  # keep x
                idx = bisect_right(candidates, last)
                if idx < len(candidates):
                    value = candidates[idx]  # replace by the smallest value above `last`
                    nxt[value] = min(nxt.get(value, inf), ops + 1)
            if not nxt:
                return -1
            best = nxt
        return min(best.values())
