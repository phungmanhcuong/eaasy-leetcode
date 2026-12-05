class AllOne:
    def __init__(self):
        self.count = {}

    def inc(self, key: str) -> None:
        self.count[key] = self.count.get(key, 0) + 1

    def dec(self, key: str) -> None:
        self.count[key] -= 1
        if self.count[key] == 0:
            del self.count[key]

    def getMaxKey(self) -> str:
        return max(self.count, key=self.count.get) if self.count else ""

    def getMinKey(self) -> str:
        return min(self.count, key=self.count.get) if self.count else ""
