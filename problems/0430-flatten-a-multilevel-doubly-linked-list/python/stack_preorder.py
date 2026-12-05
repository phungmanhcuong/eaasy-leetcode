class Solution:
    def flatten(self, head: "Optional[Node]") -> "Optional[Node]":
        if not head:
            return None
        stack = [head]
        prev = None
        while stack:
            node = stack.pop()
            if prev:
                prev.next = node
                node.prev = prev
            if node.next:
                stack.append(node.next)  # comes after everything below the child
            if node.child:
                stack.append(node.child)  # popped first: the child level comes directly behind the node
                node.child = None
            prev = node
        return head
