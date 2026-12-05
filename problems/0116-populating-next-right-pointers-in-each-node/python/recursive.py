class Solution:
    def connect(self, root: "Optional[Node]") -> "Optional[Node]":
        if not root or not root.left:
            return root
        root.left.next = root.right
        if root.next:
            root.right.next = root.next.left  # root.next was set by the parent before this call
        self.connect(root.left)
        self.connect(root.right)
        return root
