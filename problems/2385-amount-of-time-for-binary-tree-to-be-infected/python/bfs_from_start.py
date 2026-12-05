class Solution:
    def amountOfTime(self, root: Optional[TreeNode], start: int) -> int:
        adj = defaultdict(list)  # values are unique, so use them as node ids
        stack = [root]
        while stack:
            v = stack.pop()
            for c in (v.left, v.right):
                if c:
                    adj[v.val].append(c.val)
                    adj[c.val].append(v.val)  # infection goes up too
                    stack.append(c)
        seen = {start}
        level, minutes = [start], -1
        while level:  # one BFS level per minute
            minutes += 1
            nxt = []
            for v in level:
                for u in adj[v]:
                    if u not in seen:
                        seen.add(u)
                        nxt.append(u)
            level = nxt
        return minutes
