class Node:
    """LeetCode's N-ary tree node."""

    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children if children is not None else []
