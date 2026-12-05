class Solution:
    def poorPigs(self, buckets: int, minutesToDie: int, minutesToTest: int) -> int:
        states = minutesToTest // minutesToDie + 1  # a pig dies in round 1, 2, ..., r, or survives
        pigs = 0
        distinguishable = 1  # number of buckets that `pigs` pigs can tell apart
        while distinguishable < buckets:
            distinguishable *= states
            pigs += 1
        return pigs
