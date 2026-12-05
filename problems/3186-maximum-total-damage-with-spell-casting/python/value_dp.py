class Solution:
    def maximumTotalDamage(self, power: List[int]) -> int:
        damage = Counter()  # value -> total damage of all its copies
        for p in power:
            damage[p] += p
        vals = sorted(damage)
        best = [0] * (len(vals) + 1)  # best[i]: using values among the first i
        j = 0  # values before index j are more than 2 below vals[i]
        for i, v in enumerate(vals):
            while vals[j] < v - 2:
                j += 1
            best[i + 1] = max(best[i], damage[v] + best[j])  # skip it, or take all its copies
        return best[-1]
