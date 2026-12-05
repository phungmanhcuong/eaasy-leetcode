class Solution:
    def validArrangement(self, pairs: List[List[int]]) -> List[List[int]]:
        out = defaultdict(list)  # unused edges leaving each node
        balance = Counter()  # outgoing minus incoming
        for a, b in pairs:
            out[a].append(b)
            balance[a] += 1
            balance[b] -= 1
        start = next((v for v, d in balance.items() if d == 1), pairs[0][0])  # the path must start here
        route, stack = [], [start]  # route: nodes in reverse order
        while stack:
            if out[stack[-1]]:
                stack.append(out[stack[-1]].pop())  # keep walking along unused edges
            else:
                route.append(stack.pop())  # stuck: this node is final in what remains
        route.reverse()
        return [[route[i], route[i + 1]] for i in range(len(pairs))]
