class Solution:
    def minimumOperations(self, root: Optional[TreeNode]) -> int:
        swaps = 0
        level = [root]
        while level:
            vals = [v.val for v in level]
            target = {x: i for i, x in enumerate(sorted(vals))}  # value -> its place in sorted order
            seen = [False] * len(vals)
            for i in range(len(vals)):
                length, j = 0, i
                while not seen[j]:  # follow the cycle
                    seen[j] = True
                    j = target[vals[j]]
                    length += 1
                swaps += max(0, length - 1)  # a cycle of length c needs c - 1 swaps
            level = [c for v in level for c in (v.left, v.right) if c]
        return swaps
