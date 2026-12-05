class Solution:
    def remainingMethods(self, n: int, k: int, invocations: List[List[int]]) -> List[int]:
        calls = defaultdict(list)
        for a, b in invocations:
            calls[a].append(b)
        bad = {k}  # suspicious: reachable from k
        stack = [k]
        while stack:
            v = stack.pop()
            for u in calls[v]:
                if u not in bad:
                    bad.add(u)
                    stack.append(u)
        if any(a not in bad and b in bad for a, b in invocations):
            return list(range(n))  # an outside method still needs a suspicious one
        return [i for i in range(n) if i not in bad]
