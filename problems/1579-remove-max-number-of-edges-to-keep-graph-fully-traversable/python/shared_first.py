class Solution:
    def maxNumEdgesToRemove(self, n: int, edges: List[List[int]]) -> int:
        def make():
            parent = list(range(n + 1))

            def union(a: int, b: int) -> bool:
                """Joins two parts; False if they were already connected (the edge is not needed)."""
                while parent[a] != a:
                    parent[a] = parent[parent[a]]
                    a = parent[a]
                while parent[b] != b:
                    parent[b] = parent[parent[b]]
                    b = parent[b]
                if a == b:
                    return False
                parent[a] = b
                return True

            return union

        alice, bob = make(), make()
        used = 0
        alice_parts = bob_parts = n
        for t, a, b in sorted(edges, key=lambda e: -e[0]):  # shared edges (type 3) first
            if t == 3:
                joined_a, joined_b = alice(a, b), bob(a, b)
                used += joined_a or joined_b
                alice_parts -= joined_a
                bob_parts -= joined_b
            elif t == 1 and alice(a, b):
                used += 1
                alice_parts -= 1
            elif t == 2 and bob(a, b):
                used += 1
                bob_parts -= 1
        if alice_parts != 1 or bob_parts != 1:
            return -1  # someone cannot reach every node
        return len(edges) - used
