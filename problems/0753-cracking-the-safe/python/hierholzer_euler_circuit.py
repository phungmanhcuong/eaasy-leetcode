class Solution:
    def crackSafe(self, n: int, k: int) -> str:
        used = set()  # edges (passwords) already walked
        order = []

        def walk(node: str) -> None:
            """Hierholzer: leave the node by every unused edge; record an edge when backing out of it."""
            for d in map(str, range(k)):
                edge = node + d  # the password typed when moving along this edge
                if edge not in used:
                    used.add(edge)
                    walk(edge[1:])  # the next node: the last n - 1 digits
                    order.append(d)

        start = "0" * (n - 1)
        walk(start)
        return "".join(order) + start  # the circuit, closed by its starting node
