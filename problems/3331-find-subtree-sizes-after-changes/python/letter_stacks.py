class Solution:
    def findSubtreeSizes(self, parent: List[int], s: str) -> List[int]:
        n = len(parent)
        children = [[] for _ in range(n)]
        for i in range(1, n):
            children[parent[i]].append(i)
        new_parent = parent[:]
        last_with = defaultdict(list)  # closest ancestor with each letter
        preorder = [0]
        last_with[s[0]].append(0)
        stack = [(0, 0)]  # (node, next child index)
        while stack:
            v, i = stack.pop()
            if i < len(children[v]):
                stack.append((v, i + 1))
                u = children[v][i]
                if last_with[s[u]]:
                    new_parent[u] = last_with[s[u]][-1]  # the closest ancestor with the same letter
                last_with[s[u]].append(u)
                preorder.append(u)
                stack.append((u, 0))
            else:
                last_with[s[v]].pop()  # leaving v's subtree
        size = [1] * n
        for v in reversed(preorder):  # children before parents (new parents are ancestors)
            if new_parent[v] >= 0:
                size[new_parent[v]] += size[v]
        return size
