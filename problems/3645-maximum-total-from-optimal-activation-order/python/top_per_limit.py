class Solution:
    def maxTotal(self, value: List[int], limit: List[int]) -> int:
        by_limit = defaultdict(list)
        for v, l in zip(value, limit):
            by_limit[l].append(v)
        return sum(sum(sorted(vals, reverse=True)[:l]) for l, vals in by_limit.items())  # the L largest per group
