class Solution:
    def validateBinaryTreeNodes(self, n: int, leftChild: List[int], rightChild: List[int]) -> bool:
        parents = [0] * n
        for c in leftChild + rightChild:
            if c != -1:
                parents[c] += 1
                if parents[c] > 1:
                    return False  # a node with two parents
        roots = [i for i in range(n) if parents[i] == 0]
        if len(roots) != 1:
            return False  # no root (a cycle) or several separate trees
        seen = 0  # count the nodes reachable from the root
        stack = [roots[0]]
        while stack:
            u = stack.pop()
            seen += 1
            stack.extend(c for c in (leftChild[u], rightChild[u]) if c != -1)
        return seen == n  # otherwise some nodes sit on a separate cycle
