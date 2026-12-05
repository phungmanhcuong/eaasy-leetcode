class Solution:
    def minimumIncrements(self, nums: List[int], target: List[int]) -> int:
        t = len(target)
        full = (1 << t) - 1
        lcm_of = [1] * (1 << t)  # lcm of each set of targets
        for mask in range(1, full + 1):
            low = (mask & -mask).bit_length() - 1
            lcm_of[mask] = lcm(lcm_of[mask & (mask - 1)], target[low])
        best = [inf] * (1 << t)  # least cost so the targets in mask are covered
        best[0] = 0
        for x in nums:
            nxt = best[:]  # this number may cover nothing
            for sub in range(1, full + 1):
                l = lcm_of[sub]
                cost = (l - x % l) % l  # step up to the next multiple of the lcm
                for mask in range(full + 1):
                    if best[mask] + cost < nxt[mask | sub]:
                        nxt[mask | sub] = best[mask] + cost
            best = nxt
        return best[full]
