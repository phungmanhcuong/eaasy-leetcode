class Solution:
    def canDistribute(self, nums: List[int], quantity: List[int]) -> bool:
        m = len(quantity)
        full = (1 << m) - 1
        need = [0] * (1 << m)  # need[mask]: total items wanted by the customers in mask
        for mask in range(1, full + 1):
            low = (mask & -mask).bit_length() - 1
            need[mask] = need[mask & (mask - 1)] + quantity[low]
        can = [False] * (1 << m)  # can[mask]: these customers can be served by the counts so far
        can[0] = True
        for count in Counter(nums).values():
            nxt = can[:]
            for mask in range(1, full + 1):
                if nxt[mask]:
                    continue
                sub = mask
                while sub:  # this number serves the customers in sub
                    if need[sub] <= count and can[mask ^ sub]:
                        nxt[mask] = True
                        break
                    sub = (sub - 1) & mask
            can = nxt
        return can[full]
