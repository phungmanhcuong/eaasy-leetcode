class Solution:
    def copyRandomList(self, head: "Optional[Node]") -> "Optional[Node]":
        if not head:
            return None
        # 1. put each copy right after its original: A -> A' -> B -> B' -> ...
        node = head
        while node:
            node.next = Node(node.val, node.next)
            node = node.next.next
        # 2. the copy of node.random is the node after node.random
        node = head
        while node:
            if node.random:
                node.next.random = node.random.next
            node = node.next.next
        # 3. separate the two lists again, restoring the original
        copy_head = head.next
        node = head
        while node:
            copy = node.next
            node.next = copy.next
            copy.next = copy.next.next if copy.next else None
            node = node.next
        return copy_head
