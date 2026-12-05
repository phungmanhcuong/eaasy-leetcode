class Solution:
    def distanceK(self, root: TreeNode, target: TreeNode, k: int) -> List[int]:
        parent = {}
        stack = [root]
        while stack:  # give every node a way up
            node = stack.pop()
            for child in (node.left, node.right):
                if child:
                    parent[child] = node
                    stack.append(child)
        seen = {target}
        level = [target]
        for _ in range(k):  # k rounds of an ordinary BFS
            nxt = []
            for node in level:
                for other in (node.left, node.right, parent.get(node)):
                    if other and other not in seen:
                        seen.add(other)
                        nxt.append(other)
            level = nxt
        return [node.val for node in level]
