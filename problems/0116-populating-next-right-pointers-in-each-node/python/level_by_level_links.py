class Solution:
    def connect(self, root: "Optional[Node]") -> "Optional[Node]":
        leftmost = root  # first node of the level whose children are being linked
        while leftmost and leftmost.left:
            node = leftmost
            while node:  # walk the finished level like a list
                node.left.next = node.right  # the two children of one parent
                if node.next:
                    node.right.next = node.next.left  # across the gap to the next parent's child
                node = node.next
            leftmost = leftmost.left
        return root
