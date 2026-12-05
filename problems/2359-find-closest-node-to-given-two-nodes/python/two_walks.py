class Solution:
    def closestMeetingNode(self, edges: List[int], node1: int, node2: int) -> int:
        def walk(start: int) -> dict:
            dist, v, d = {}, start, 0
            while v != -1 and v not in dist:  # stop at a dead end or a loop
                dist[v] = d
                v, d = edges[v], d + 1
            return dist

        d1, d2 = walk(node1), walk(node2)
        common = [v for v in d1 if v in d2]
        return min(common, key=lambda v: (max(d1[v], d2[v]), v)) if common else -1
