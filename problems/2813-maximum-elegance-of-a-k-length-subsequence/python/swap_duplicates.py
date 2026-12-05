class Solution:
    def findMaximumElegance(self, items: List[List[int]], k: int) -> int:
        a = sorted(items, key=lambda it: -it[0])  # most profit first
        cats = set()
        repeats = []  # profits of chosen items whose category was already there (cheapest on top)
        profit = 0
        for p, c in a[:k]:
            profit += p
            if c in cats:
                repeats.append(p)
            cats.add(c)
        best = profit + len(cats) ** 2
        for p, c in a[k:]:
            if not repeats:
                break
            if c not in cats:  # a new category: trade the cheapest repeat for it
                cats.add(c)
                profit += p - repeats.pop()
                best = max(best, profit + len(cats) ** 2)
        return best
