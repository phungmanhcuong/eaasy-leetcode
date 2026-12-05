class Solution:
    def equationsPossible(self, equations: List[str]) -> bool:
        parent = {c: c for c in "abcdefghijklmnopqrstuvwxyz"}

        def find(x: str) -> str:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for eq in equations:
            if eq[1] == "=":
                parent[find(eq[0])] = find(eq[3])
        # an inequality fails iff the equalities force its two sides to be equal
        return all(find(eq[0]) != find(eq[3]) for eq in equations if eq[1] == "!")
