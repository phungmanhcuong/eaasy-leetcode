class Solution:
    def cloneGraph(self, node: Optional["Node"]) -> Optional["Node"]:
        if not node:
            return None
        copy_of = {node: Node(node.val)}
        queue = deque([node])
        while queue:
            cur = queue.popleft()
            for nb in cur.neighbors:
                if nb not in copy_of:  # first time this node is reached: create its clone
                    copy_of[nb] = Node(nb.val)
                    queue.append(nb)
                copy_of[cur].neighbors.append(copy_of[nb])  # every edge is copied when its start is processed
        return copy_of[node]
