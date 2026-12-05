class Solution:
    def networkBecomesIdle(self, edges: List[List[int]], patience: List[int]) -> int:
        n = len(patience)
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        dist = [-1] * n
        dist[0] = 0
        queue = deque([0])
        while queue:  # shortest hop counts from the master server
            v = queue.popleft()
            for u in adj[v]:
                if dist[u] == -1:
                    dist[u] = dist[v] + 1
                    queue.append(u)
        latest = 0
        for i in range(1, n):
            round_trip = 2 * dist[i]
            last_send = (round_trip - 1) // patience[i] * patience[i]  # the last resend before the reply
            latest = max(latest, last_send + round_trip)  # that message's reply arrives here
        return latest + 1  # the first second with nothing in flight
