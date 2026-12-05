class CustomFunction:
    """LeetCode's hidden interface: a function that increases strictly in both arguments."""

    _FUNCTIONS = {
        1: lambda x, y: x + y,
        2: lambda x, y: x * y,
        3: lambda x, y: x * x + y,
        4: lambda x, y: x + y * y,
        5: lambda x, y: x * x + y * y,
        6: lambda x, y: (x + y) * (x + y),
        7: lambda x, y: x ** 3 + y ** 3,
        8: lambda x, y: x * x * y,
        9: lambda x, y: x * y * y,
    }

    def __init__(self, function_id):
        self._f = self._FUNCTIONS[function_id]

    def f(self, x: int, y: int) -> int:
        return self._f(x, y)
