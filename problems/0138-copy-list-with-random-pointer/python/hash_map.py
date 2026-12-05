class Solution:
    def copyRandomList(self, head: "Optional[Node]") -> "Optional[Node]":
        copy_of = {None: None}  # original node -> its copy; None maps to None
        node = head
        while node:
            copy_of[node] = Node(node.val)  # pass 1: create every copy
            node = node.next
        node = head
        while node:
            copy = copy_of[node]  # pass 2: translate both pointers through the map
            copy.next = copy_of[node.next]
            copy.random = copy_of[node.random]
            node = node.next
        return copy_of[head]
