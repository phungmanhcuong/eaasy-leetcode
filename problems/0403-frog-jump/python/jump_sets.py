class Solution:
    def canCross(self, stones: List[int]) -> bool:
        jumps = {s: set() for s in stones}  # stone position -> jump lengths that can land on it
        jumps[0].add(0)  # standing on the first stone "after a jump of 0": the next jump can only be 1
        for s in stones:
            for k in jumps[s]:
                for nxt in (k - 1, k, k + 1):
                    if nxt > 0 and s + nxt in jumps:
                        jumps[s + nxt].add(nxt)
        return bool(jumps[stones[-1]])
