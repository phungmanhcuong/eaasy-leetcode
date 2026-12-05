class Iterator:
    """Stand-in for LeetCode's Iterator class: only next() and hasNext() are available."""

    def __init__(self, nums):
        self._nums = list(nums)
        self._pos = 0

    def hasNext(self) -> bool:
        return self._pos < len(self._nums)

    def next(self) -> int:
        self._pos += 1
        return self._nums[self._pos - 1]
