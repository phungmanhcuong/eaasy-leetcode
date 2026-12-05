class Solution:
    def isValidSerialization(self, preorder: str) -> bool:
        stack = []
        for token in preorder.split(","):
            stack.append(token)
            # a node followed by two null children is a finished subtree: it acts like a single '#'
            while len(stack) >= 3 and stack[-1] == "#" and stack[-2] == "#" and stack[-3] != "#":
                del stack[-3:]
                stack.append("#")
        return stack == ["#"]
