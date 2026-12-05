class Solution:
    def baseUnitConversions(self, conversions: List[List[int]]) -> List[int]:
        mod = 10**9 + 7
        children = defaultdict(list)
        for src, dst, factor in conversions:
            children[src].append((dst, factor))
        amount = [0] * (len(conversions) + 1)  # how many of unit i make one unit 0
        amount[0] = 1
        stack = [0]
        while stack:
            u = stack.pop()
            for v, factor in children[u]:
                amount[v] = amount[u] * factor % mod  # one u is factor of unit v
                stack.append(v)
        return amount
