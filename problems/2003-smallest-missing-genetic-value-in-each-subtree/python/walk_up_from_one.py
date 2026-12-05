class Solution:
    def smallestMissingValueSubtree(self, parents: List[int], nums: List[int]) -> List[int]:
        n = len(parents)
        res = [1] * n  # a subtree without the value 1 is missing 1
        if 1 not in nums:
            return res
        children = defaultdict(list)
        for i in range(1, n):
            children[parents[i]].append(i)
        present = set()
        visited = [False] * n
        missing = 1
        v = nums.index(1)
        while v != -1:  # only the node with 1 and its ancestors can do better
            stack = [v]
            while stack:  # add the part of v's subtree not seen yet
                u = stack.pop()
                if not visited[u]:
                    visited[u] = True
                    present.add(nums[u])
                    stack.extend(children[u])
            while missing in present:
                missing += 1  # only ever moves up: subtrees only grow as we climb
            res[v] = missing
            v = parents[v]
        return res
