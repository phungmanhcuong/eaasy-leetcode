class Solution:
    def isSubPath(self, head: Optional[ListNode], root: Optional[TreeNode]) -> bool:
        def match_from(lst: Optional[ListNode], node: Optional[TreeNode]) -> bool:
            """Does the list, starting at `lst`, follow a downward path starting exactly at `node`?"""
            if lst is None:
                return True  # the whole list was matched
            if node is None or node.val != lst.val:
                return False
            return match_from(lst.next, node.left) or match_from(lst.next, node.right)

        stack = [root]
        while stack:  # try every tree node as the start of the path
            node = stack.pop()
            if node:
                if match_from(head, node):
                    return True
                stack.extend((node.left, node.right))
        return False
