class Solution:
    def maximumInvitations(self, favorite: List[int]) -> int:
        n = len(favorite)
        indegree = [0] * n
        for f in favorite:
            indegree[f] += 1
        chain = [0] * n  # the longest chain of people leading into each person
        queue = deque(i for i in range(n) if indegree[i] == 0)
        while queue:  # peel off everyone not on a cycle
            v = queue.popleft()
            f = favorite[v]
            chain[f] = max(chain[f], chain[v] + 1)
            indegree[f] -= 1
            if indegree[f] == 0:
                queue.append(f)
        biggest_cycle = pairs_with_chains = 0
        for i in range(n):
            if indegree[i] == 0:
                continue  # not on a cycle, or its cycle was already counted
            length, v = 0, i
            while indegree[v]:
                indegree[v] = 0  # mark the cycle as visited
                length += 1
                v = favorite[v]
            if length == 2:  # two people who like each other: chains can attach on both sides
                pairs_with_chains += 2 + chain[i] + chain[favorite[i]]
            else:
                biggest_cycle = max(biggest_cycle, length)
        return max(biggest_cycle, pairs_with_chains)  # all pairs can share one table
