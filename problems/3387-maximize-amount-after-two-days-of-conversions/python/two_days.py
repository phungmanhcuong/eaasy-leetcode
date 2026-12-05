class Solution:
    def maxAmount(self, initialCurrency: str, pairs1: List[List[str]], rates1: List[float],
                  pairs2: List[List[str]], rates2: List[float]) -> float:
        def rates(pairs, rate):
            """How much of each reachable currency one unit of the start buys."""
            adj = defaultdict(list)
            for (a, b), r in zip(pairs, rate):
                adj[a].append((b, r))
                adj[b].append((a, 1 / r))  # the reverse trade
            amount = {initialCurrency: 1.0}
            stack = [initialCurrency]
            while stack:
                v = stack.pop()
                for u, r in adj[v]:
                    if u not in amount:
                        amount[u] = amount[v] * r
                        stack.append(u)
            return amount

        day1, day2 = rates(pairs1, rates1), rates(pairs2, rates2)
        return max([1.0] + [day1[c] / day2[c] for c in day1 if c in day2])  # go to c on day 1, back on day 2
