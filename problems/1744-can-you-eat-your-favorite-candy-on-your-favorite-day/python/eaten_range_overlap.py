class Solution:
    def canEat(self, candiesCount: List[int], queries: List[List[int]]) -> List[bool]:
        before = [0, *accumulate(candiesCount)]  # candies of all types before type i
        res = []
        for t, day, cap in queries:
            fewest = day + 1  # eating at least one candy every day
            most = (day + 1) * cap  # eating as many as allowed every day
            # candies of type t are candy numbers before[t] + 1 .. before[t + 1] in eating order
            res.append(fewest <= before[t + 1] and most > before[t])
        return res
