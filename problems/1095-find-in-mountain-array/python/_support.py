class MountainArray:
    """LeetCode's hidden interface: read-only access to the mountain array, with the calls counted."""

    def __init__(self, values):
        self._values = list(values)
        self.calls = 0

    def get(self, index: int) -> int:
        self.calls += 1
        return self._values[index]

    def length(self) -> int:
        return len(self._values)
