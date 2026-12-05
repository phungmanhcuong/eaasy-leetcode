class Solution:
    def profitableSchemes(self, n: int, minProfit: int, group: List[int], profit: List[int]) -> int:
        mod = 1_000_000_007

        @cache
        def count(i: int, members: int, need: int) -> int:
            """Subsets of crimes i.. that fit in `members` and bring at least `need` more profit."""
            if i == len(group):
                return 1 if need == 0 else 0
            res = count(i + 1, members, need)  # skip crime i
            if group[i] <= members:
                res += count(i + 1, members - group[i], max(0, need - profit[i]))  # commit it
            return res % mod

        return count(0, n, minProfit)
