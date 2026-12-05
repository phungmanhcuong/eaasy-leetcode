class Solution:
    def lexSmallestNegatedPerm(self, n: int, target: int) -> List[int]:
        total = n * (n + 1) // 2
        diff = total - target
        if diff < 0 or diff % 2 or diff // 2 > total:
            return []  # no set of negated numbers gives this sum
        need = diff // 2  # the negated numbers must add up to this
        negated = set()
        for x in range(n, 0, -1):
            if x <= need:  # take the biggest numbers that still fit
                negated.add(x)
                need -= x
        return [-x for x in range(n, 0, -1) if x in negated] + [x for x in range(1, n + 1) if x not in negated]
