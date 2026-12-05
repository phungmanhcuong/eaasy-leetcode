class Node:
    """LeetCode's node of a multilevel doubly linked list."""

    def __init__(self, val=0, prev=None, next=None, child=None):
        self.val = val
        self.prev = prev
        self.next = next
        self.child = child
