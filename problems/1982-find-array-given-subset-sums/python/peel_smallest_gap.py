class Solution:
    def recoverArray(self, n: int, sums: List[int]) -> List[int]:
        cur = sorted(sums)
        res = []
        for _ in range(n):
            d = cur[1] - cur[0]  # the absolute value of some element
            without, with_ = [], []  # subset sums without it; the same subsets plus it (d larger)
            waiting = Counter()
            for s in cur:  # pair every sum s with s + d, smallest first
                if waiting[s]:
                    waiting[s] -= 1
                    with_.append(s)
                else:
                    without.append(s)
                    waiting[s + d] += 1
            if 0 in without:  # the empty set is on this side: the element is +d
                res.append(d)
                cur = without
            else:  # otherwise the element is -d, and the other half holds the empty set
                res.append(-d)
                cur = with_
        return res
