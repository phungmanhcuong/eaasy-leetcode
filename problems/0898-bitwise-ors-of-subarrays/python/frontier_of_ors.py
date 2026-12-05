class Solution:
    def subarrayBitwiseORs(self, arr: List[int]) -> int:
        seen = set()
        ending = set()  # ORs of the subarrays that end at the previous index
        for x in arr:
            ending = {v | x for v in ending} | {x}  # extend each of them by x, or start at x
            seen |= ending
        return len(seen)
