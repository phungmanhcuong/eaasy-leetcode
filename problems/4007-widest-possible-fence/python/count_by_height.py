class Solution:
    def maximumWidth(self, planks: List[int]) -> int:
        count = Counter(planks)
        values = list(count)
        pairs = Counter()  # height -> how many pairs can make it
        for a, v in enumerate(values):
            pairs[2 * v] += count[v] // 2  # two planks of the same height
            for w in values[a + 1:]:
                pairs[v + w] += min(count[v], count[w])
        return max(count[h] + pairs[h] for h in set(count) | set(pairs))  # singles plus pairs
