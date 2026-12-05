class Solution:
    def isValidSerialization(self, preorder: str) -> bool:
        slots = 1  # places where a node is still expected; at the start: the root
        for token in preorder.split(","):
            if slots == 0:
                return False  # the tree is already complete, yet more tokens follow
            slots -= 1  # this token fills one slot
            if token != "#":
                slots += 2  # a real node opens slots for its two children
        return slots == 0
