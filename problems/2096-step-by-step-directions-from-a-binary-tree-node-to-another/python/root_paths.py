class Solution:
    def getDirections(self, root: Optional[TreeNode], startValue: int, destValue: int) -> str:
        paths = {}
        stack = [(root, "")]  # (node, letters from the root); no recursion: the tree can be deep
        while stack and len(paths) < 2:
            v, path = stack.pop()
            if v.val in (startValue, destValue):
                paths[v.val] = path
            if v.left:
                stack.append((v.left, path + "L"))
            if v.right:
                stack.append((v.right, path + "R"))
        a, b = paths[startValue], paths[destValue]
        common = 0
        while common < min(len(a), len(b)) and a[common] == b[common]:
            common += 1  # the shared part leads to the lowest common ancestor
        return "U" * (len(a) - common) + b[common:]
