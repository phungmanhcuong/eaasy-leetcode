class LRUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.map = OrderedDict()  # least recent first, most recent last

    def get(self, key: int) -> int:
        if key not in self.map:
            return -1
        self.map.move_to_end(key)
        return self.map[key]

    def put(self, key: int, value: int) -> None:
        self.map[key] = value
        self.map.move_to_end(key)
        if len(self.map) > self.capacity:
            self.map.popitem(last=False)  # drop the least recent entry
