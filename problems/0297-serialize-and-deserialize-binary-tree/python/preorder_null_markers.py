class Codec:
    def serialize(self, root):
        parts = []

        def write(node) -> None:
            if not node:
                parts.append("#")  # the marker is what makes the shape recoverable
                return
            parts.append(str(node.val))
            write(node.left)
            write(node.right)

        write(root)
        return ",".join(parts)

    def deserialize(self, data):
        tokens = iter(data.split(","))

        def read():
            token = next(tokens)
            if token == "#":
                return None
            node = TreeNode(int(token))
            node.left = read()  # the left subtree's tokens come next ...
            node.right = read()  # ... and the right subtree's directly after them
            return node

        return read()
