class Solution:
    def deleteNode(self, node):
        while node.next.next:
            node.val = node.next.val  # pull each later value one node forward
            node = node.next
        node.val = node.next.val
        node.next = None  # the last node is the one that disappears
