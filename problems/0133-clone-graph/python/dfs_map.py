class Solution:
    def cloneGraph(self, node: Optional["Node"]) -> Optional["Node"]:
        copy_of = {}  # original -> clone; also the "visited" record

        def clone(original: "Node") -> "Node":
            if original in copy_of:
                return copy_of[original]  # already cloned (or being cloned): reuse it
            copy = Node(original.val)
            copy_of[original] = copy  # register BEFORE visiting the neighbours, or a cycle recurses for ever
            copy.neighbors = [clone(nb) for nb in original.neighbors]
            return copy

        return clone(node) if node else None
