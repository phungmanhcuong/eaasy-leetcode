class LFUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.value = {}
        self.freq = {}  # key -> number of uses
        self.keys_at = defaultdict(OrderedDict)  # frequency -> keys with it, least recently used first
        self.min_freq = 0  # smallest frequency present in the cache

    def _touch(self, key: int) -> None:
        """Moves the key from its frequency bucket to the next one."""
        f = self.freq[key]
        self.freq[key] = f + 1
        del self.keys_at[f][key]
        if not self.keys_at[f]:
            del self.keys_at[f]  # drop empty buckets, so memory stays O(capacity)
            if f == self.min_freq:
                self.min_freq = f + 1  # the key itself now sits at f + 1
        self.keys_at[f + 1][key] = True  # most recent at the end

    def get(self, key: int) -> int:
        if key not in self.value:
            return -1
        self._touch(key)
        return self.value[key]

    def put(self, key: int, value: int) -> None:
        if self.capacity == 0:
            return
        if key in self.value:
            self.value[key] = value
            self._touch(key)
            return
        if len(self.value) == self.capacity:
            # least frequent; among those the least recently used
            victim, _ = self.keys_at[self.min_freq].popitem(last=False)
            del self.value[victim]
            del self.freq[victim]
        self.value[key] = value
        self.freq[key] = 1
        self.keys_at[1][key] = True
        self.min_freq = 1  # a new key always has the smallest frequency
