class NestedInteger:
    """Stand-in for LeetCode's NestedInteger: holds either one integer or a list of NestedInteger."""

    def __init__(self, value=None):
        self._value = value
        self._list = [] if value is None else None

    def isInteger(self) -> bool:
        return self._value is not None

    def getInteger(self):
        return self._value

    def setInteger(self, value: int) -> None:
        self._value = value
        self._list = None

    def add(self, elem) -> None:
        if self._list is None:
            self._list = []
            self._value = None
        self._list.append(elem)

    def getList(self):
        return self._list if self._list is not None else []
