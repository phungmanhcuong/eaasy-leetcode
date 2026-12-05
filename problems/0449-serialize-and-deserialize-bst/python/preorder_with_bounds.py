class Codec:
    def serialize(self, root: Optional[TreeNode]) -> str:
        vals = []

        def write(node: Optional[TreeNode]) -> None:
            if node:  # no marker for None: the ordering of the keys will restore the shape
                vals.append(str(node.val))
                write(node.left)
                write(node.right)

        write(root)
        return ",".join(vals)

    def deserialize(self, data: str) -> Optional[TreeNode]:
        values = [int(x) for x in data.split(",")] if data else []
        pos = 0

        def build(low: float, high: float) -> Optional[TreeNode]:
            """Builds the subtree whose keys lie strictly between low and high, consuming values from pos."""
            nonlocal pos
            if pos == len(values) or not low < values[pos] < high:
                return None  # the next value does not belong to this subtree
            node = TreeNode(values[pos])
            pos += 1
            node.left = build(low, node.val)
            node.right = build(node.val, high)
            return node

        return build(-inf, inf)
