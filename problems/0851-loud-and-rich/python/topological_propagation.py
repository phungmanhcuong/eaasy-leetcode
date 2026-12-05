class Solution:
    def loudAndRich(self, richer: List[List[int]], quiet: List[int]) -> List[int]:
        n = len(quiet)
        poorer = [[] for _ in range(n)]  # poorer[x]: people directly poorer than x
        richer_count = [0] * n  # directly richer people not processed yet
        for a, b in richer:
            poorer[a].append(b)
            richer_count[b] += 1
        answer = list(range(n))
        queue = deque(x for x in range(n) if richer_count[x] == 0)  # nobody is richer: final
        while queue:
            x = queue.popleft()
            for y in poorer[x]:
                if quiet[answer[x]] < quiet[answer[y]]:
                    answer[y] = answer[x]  # x's answer already includes everyone richer than x
                richer_count[y] -= 1
                if richer_count[y] == 0:
                    queue.append(y)
        return answer
