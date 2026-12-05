class Solution:
    def flatten(self, head: "Optional[Node]") -> "Optional[Node]":
        node = head
        while node:
            if node.child:
                child = node.child
                tail = child
                while tail.next:
                    tail = tail.next  # last node of the child level (its own children are handled later)
                tail.next = node.next  # the rest of this level follows the child level
                if node.next:
                    node.next.prev = tail
                node.next = child  # the child level follows the node
                child.prev = node
                node.child = None
            node = node.next
        return head
