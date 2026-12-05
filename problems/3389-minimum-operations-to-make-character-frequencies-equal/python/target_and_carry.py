class Solution:
    def makeStringGood(self, s: str) -> int:
        count = [0] * 26
        for c in s:
            count[ord(c) - 97] += 1
        best = inf
        for t in range(1, max(count) + 1):  # every letter ends with 0 or t copies
            # cost_zero / cost_t: best cost so far if the previous letter ended with 0 / t copies
            # spare_zero / spare_t: how many copies that previous letter can pass on to this one
            cost_zero, cost_t, spare_zero, spare_t = 0, inf, 0, 0
            for c in count:
                new_zero = min(cost_zero, cost_t) + c  # all c copies go (deleted or passed on)
                if c >= t:
                    new_t = min(cost_zero, cost_t) + (c - t)  # the extras go
                else:  # passed-on copies fill the gap for free
                    new_t = min(cost_zero + max(0, t - c - spare_zero), cost_t + max(0, t - c - spare_t))
                spare_zero, spare_t = c, max(0, c - t)
                cost_zero, cost_t = new_zero, new_t
            best = min(best, cost_zero, cost_t)
        return best
