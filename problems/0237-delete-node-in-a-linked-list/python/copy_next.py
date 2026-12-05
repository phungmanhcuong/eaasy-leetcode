class Solution:
    def deleteNode(self, node):
        node.val = node.next.val  # this node takes over its successor's value ...
        node.next = node.next.next  # ... and the successor is removed instead
