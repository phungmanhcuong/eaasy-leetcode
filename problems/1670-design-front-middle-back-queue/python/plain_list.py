class FrontMiddleBackQueue:
    def __init__(self):
        self.items = []

    def pushFront(self, val: int) -> None:
        self.items.insert(0, val)

    def pushMiddle(self, val: int) -> None:
        self.items.insert(len(self.items) // 2, val)  # with an even count, it goes in the exact middle

    def pushBack(self, val: int) -> None:
        self.items.append(val)

    def popFront(self) -> int:
        return self.items.pop(0) if self.items else -1

    def popMiddle(self) -> int:
        return self.items.pop((len(self.items) - 1) // 2) if self.items else -1  # the left of two middles

    def popBack(self) -> int:
        return self.items.pop() if self.items else -1
