class Solution:
    def connect(self, root: "Node") -> "Node":
        level_start = root  # first node of a level that is already linked
        while level_start:
            dummy = tail = Node(0)  # placeholder in front of the next level's list
            node = level_start
            while node:
                if node.left:
                    tail.next = node.left  # append each existing child to the next level's list
                    tail = tail.next
                if node.right:
                    tail.next = node.right
                    tail = tail.next
                node = node.next
            level_start = dummy.next  # the first child found, wherever it is
        return root
